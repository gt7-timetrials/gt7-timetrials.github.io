package io.github.gt7timetrials;

import android.Manifest;
import android.app.Activity;
import android.content.ContentValues;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.PackageManager;
import android.graphics.Typeface;
import android.net.ConnectivityManager;
import android.net.LinkAddress;
import android.net.LinkProperties;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.content.Context;
import android.os.Environment;
import android.provider.MediaStore;
import android.text.InputType;
import android.view.Gravity;
import android.view.View;
import android.view.WindowManager;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;

import org.json.JSONObject;

import io.github.gt7timetrials.recorder.R;

import java.io.OutputStream;
import java.net.Inet4Address;
import java.nio.charset.StandardCharsets;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Locale;

/**
 * The owner's recorder (not on Google Play): records GT7's telemetry like tools/telemetry.py, with a plain screen:
 * Start, the laps as they finish (replays marked), Stop and save to Downloads, Share. The file is the same CSV as the
 * laptop recorder's (Telemetry.HEADER), named the same way, for the reference laps, daily races and Circuit
 * Experience runs. The recording lives in a static Session, so it carries on with the phone locked or the screen
 * rotated; RecordingService keeps the app running meanwhile.
 */
public class RecorderActivity extends Activity {
    /** One recording, kept while the app runs (it outlives the screen). */
    private static final class Session {
        Recorder recorder;
        Thread thread;
        boolean running;
        String status = "Ready. Start GT7, then tap Start recording.";
        boolean statusWarn;
        final List<String> laps = new ArrayList<>();
        int replays, driven;
        String csv;       // the finished recording, once stopped
        Uri savedUri;     // where it was saved
        String savedName;
    }

    private static Session session = new Session();
    private static volatile RecorderActivity shown; // the screen showing now, if any
    private static Context app; // to stop the service even with no screen showing

    private TextView status, laps, saved;
    private EditText address;
    private Button start, stop, save, share, again;
    private SharedPreferences prefs;

    @Override
    protected void onCreate(Bundle state) {
        super.onCreate(state);
        app = getApplicationContext();
        prefs = getSharedPreferences("recorder", MODE_PRIVATE);
        int pad = dp(16);
        LinearLayout col = new LinearLayout(this);
        col.setOrientation(LinearLayout.VERTICAL);
        col.setPadding(pad, pad, pad, pad);

        TextView title = text(22, true);
        title.setText(R.string.app_name);
        col.addView(title);
        TextView about = text(14, false);
        about.setText("Records GT7's telemetry from the PlayStation on this Wi-Fi network, your driving or a replay, and saves it "
                + "to Downloads as a CSV file, like the laptop recorder.");
        col.addView(about);

        address = new EditText(this);
        address.setHint("PlayStation address (optional: found by itself)");
        address.setInputType(InputType.TYPE_CLASS_PHONE);
        address.setText(prefs.getString("ip", ""));
        col.addView(address);

        start = button("Start recording", v -> startRecording());
        stop = button("Stop", v -> stopRecording());
        save = button("Save to Downloads", v -> saveRecording());
        share = button("Share the file", v -> shareRecording());
        again = button("New recording", v -> newRecording());
        for (Button b : new Button[]{start, stop, save, share, again}) col.addView(b);

        status = text(16, false);
        status.setPadding(0, dp(12), 0, dp(8));
        col.addView(status);
        laps = text(16, false);
        laps.setTypeface(Typeface.MONOSPACE);
        col.addView(laps);
        saved = text(14, false);
        saved.setPadding(0, dp(12), 0, 0);
        col.addView(saved);

        ScrollView scroll = new ScrollView(this);
        scroll.addView(col);
        setContentView(scroll);
        if (Build.VERSION.SDK_INT >= 33 && checkSelfPermission(Manifest.permission.POST_NOTIFICATIONS) != PackageManager.PERMISSION_GRANTED) {
            requestPermissions(new String[]{Manifest.permission.POST_NOTIFICATIONS}, 1); // the "Recording" notification
        }
        shown = this;
        refresh();
    }

    @Override
    protected void onDestroy() {
        if (shown == this) shown = null;
        super.onDestroy();
    }

    private int dp(int v) {
        return Math.round(v * getResources().getDisplayMetrics().density);
    }

    private TextView text(int sp, boolean bold) {
        TextView t = new TextView(this);
        t.setTextSize(sp);
        if (bold) t.setTypeface(Typeface.DEFAULT_BOLD);
        return t;
    }

    private Button button(String label, View.OnClickListener click) {
        Button b = new Button(this);
        b.setText(label);
        b.setAllCaps(false);
        b.setGravity(Gravity.CENTER);
        b.setOnClickListener(click);
        return b;
    }

    /** Shows the session as it stands: which buttons apply, the status line, the laps, the saved file. */
    private void refresh() {
        Session s = session;
        boolean done = !s.running && s.recorder != null; // stopped: save it, or start a new one
        start.setVisibility(!s.running && s.recorder == null ? View.VISIBLE : View.GONE);
        address.setEnabled(!s.running && s.recorder == null);
        stop.setVisibility(s.running ? View.VISIBLE : View.GONE);
        save.setVisibility(done && s.csv != null && s.savedUri == null ? View.VISIBLE : View.GONE);
        share.setVisibility(s.savedUri != null ? View.VISIBLE : View.GONE);
        again.setVisibility(done ? View.VISIBLE : View.GONE);
        status.setText(s.status);
        status.setTextColor(s.statusWarn ? 0xFFC62828 : laps.getCurrentTextColor());
        StringBuilder l = new StringBuilder();
        for (String line : s.laps) l.append(line).append('\n');
        if (s.laps.isEmpty() && (s.running || s.csv != null)) l.append("No complete lap yet.");
        laps.setText(l.toString());
        saved.setText(s.savedName == null ? "" : "Saved to Downloads as " + s.savedName + ".");
        if (s.running) getWindow().addFlags(WindowManager.LayoutParams.FLAG_KEEP_SCREEN_ON);
        else getWindow().clearFlags(WindowManager.LayoutParams.FLAG_KEEP_SCREEN_ON);
    }

    private static void update() {
        RecorderActivity a = shown;
        if (a != null) a.runOnUiThread(a::refresh);
    }

    private static void say(String text, boolean warn) {
        session.status = text;
        session.statusWarn = warn;
    }

    /** An event from the Recorder (on its thread): the same JSON the app's website gets. */
    private static void event(Session s, String json) {
        if (s != session) return; // an earlier recording, already replaced
        try {
            JSONObject e = new JSONObject(json);
            switch (e.getString("type")) {
                case "searching":
                    say("Looking for your PlayStation" + (e.optString("network").isEmpty() ? "" : " on " + e.optString("network"))
                            + ". Make sure GT7 is running.", false);
                    break;
                case "slow":
                    say("Still looking for your PlayStation. Check GT7 is running and the phone is on the same Wi-Fi, "
                            + "or type its address in (PS5: Settings > Network > Connection Status).", true);
                    break;
                case "connected":
                    say("Connected to " + e.getString("ip") + ". Drive, or play the replay: every complete lap is kept.", false);
                    break;
                case "state":
                    String st = e.getString("state");
                    say(st.equals("driving") ? "Recording: on track."
                            : st.equals("replay") ? "Recording: replay playing."
                            : st.equals("paused") ? "Recording: paused." : "Recording: in the menus.", false);
                    break;
                case "silent":
                    say("No data for " + e.getInt("seconds") + " s. Is GT7 still running? Still trying…", true);
                    break;
                case "dropout":
                    say("The connection dropped for " + e.getString("seconds") + " s: the lap in progress may be incomplete.", true);
                    break;
                case "lap":
                    boolean replay = e.optBoolean("replay"), gap = e.optBoolean("dropout");
                    if (replay) s.replays++; else s.driven++;
                    s.laps.add("Lap " + e.getInt("lap") + "  " + e.getString("time") + (replay ? "  replay" : "")
                            + (gap ? "  ⚠ dropout" : ""));
                    break;
                case "error":
                    say(e.getString("message"), true);
                    finish(s);
                    break;
                case "stopped":
                    finish(s);
                    if (!s.statusWarn) say(s.laps.isEmpty() ? "Stopped. No complete lap was recorded."
                            : "Stopped: " + s.laps.size() + (s.laps.size() == 1 ? " lap" : " laps") + ". Save it to Downloads.", false);
                    break;
                default:
                    break;
            }
        } catch (Exception ignored) {
            // an event this screen doesn't know: nothing to show
        }
        update();
    }

    private static void finish(Session s) {
        if (!s.running) return;
        s.running = false;
        s.csv = s.recorder.packets() > 0 ? s.recorder.csv() : null; // nothing received: nothing to save
        if (app != null) RecordingService.stop(app);
    }

    private void startRecording() {
        String ip = address.getText().toString().trim();
        prefs.edit().putString("ip", ip).apply();
        Session s = new Session();
        session = s;
        Network net = homeNetwork();
        s.recorder = new Recorder(json -> event(s, json), ip, ipv4(net), sock -> {
            if (net != null) net.bindSocket(sock);
        });
        s.running = true;
        say("Starting…", false);
        RecordingService.start(this);
        s.thread = new Thread(s.recorder, "recorder");
        s.thread.start();
        refresh();
    }

    private void stopRecording() {
        Session s = session;
        if (s.recorder != null) s.recorder.stop(); // it reports "stopped" when it has let go
        say("Stopping…", false);
        refresh();
    }

    /** Saves the recording to Downloads, named like the laptop recorder's files (telemetry_YYYYMMDD_HHMMSS.csv). */
    private void saveRecording() {
        Session s = session;
        if (s.csv == null) return;
        String name = "telemetry_" + new SimpleDateFormat("yyyyMMdd_HHmmss", Locale.ROOT).format(new Date()) + ".csv";
        ContentValues v = new ContentValues();
        v.put(MediaStore.Downloads.DISPLAY_NAME, name);
        v.put(MediaStore.Downloads.MIME_TYPE, "text/csv");
        v.put(MediaStore.Downloads.RELATIVE_PATH, Environment.DIRECTORY_DOWNLOADS);
        try {
            Uri uri = getContentResolver().insert(MediaStore.Downloads.EXTERNAL_CONTENT_URI, v);
            if (uri == null) throw new IllegalStateException("no file");
            try (OutputStream out = getContentResolver().openOutputStream(uri)) {
                out.write(s.csv.getBytes(StandardCharsets.UTF_8));
            }
            s.savedUri = uri;
            s.savedName = name;
            say("Saved. Share it, or attach it from Downloads.", false);
        } catch (Exception e) {
            say("Couldn't save the file: " + e.getMessage(), true);
        }
        refresh();
    }

    private void shareRecording() {
        Session s = session;
        if (s.savedUri == null) return;
        Intent send = new Intent(Intent.ACTION_SEND);
        send.setType("text/csv");
        send.putExtra(Intent.EXTRA_STREAM, s.savedUri);
        send.addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION);
        startActivity(Intent.createChooser(send, s.savedName));
    }

    private void newRecording() {
        session = new Session();
        refresh();
    }

    /** The phone's Wi-Fi (or Ethernet) network, so the search goes there even if mobile data or a VPN is on. */
    private Network homeNetwork() {
        ConnectivityManager cm = getSystemService(ConnectivityManager.class);
        for (Network n : cm.getAllNetworks()) {
            NetworkCapabilities c = cm.getNetworkCapabilities(n);
            if (c != null && (c.hasTransport(NetworkCapabilities.TRANSPORT_WIFI) || c.hasTransport(NetworkCapabilities.TRANSPORT_ETHERNET))) return n;
        }
        return null;
    }

    private String ipv4(Network n) {
        LinkProperties lp = n == null ? null : getSystemService(ConnectivityManager.class).getLinkProperties(n);
        if (lp == null) return null;
        for (LinkAddress a : lp.getLinkAddresses()) if (a.getAddress() instanceof Inet4Address) return a.getAddress().getHostAddress();
        return null;
    }
}
