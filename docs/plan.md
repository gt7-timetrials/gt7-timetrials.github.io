# Plan

What's next for the site and the Android app, in order. A free hobby project for GT7 time trials, daily races and
Super License tests: keep it simple, and only take on what one person can look after.

## Next up

0. **Circuit Experience** (owner, 20 November: the biggest step for wider use, so players can learn every track).
   A tab like Super License: each track's **full lap only** (not the sectors), with its gold, silver and bronze times,
   against **GT7's own demonstration run** of the full lap. Only the tracks recorded so far are shown, added one by one.
   - [x] The tab on beta (20 November): `data/circuit/circuits.json` (track, car, medal times, an `id` such as
         `suzuka`) and the demonstration run in `data/circuit/laps/<id>.csv`; a track shows once it has both. Until
         then the tab says they're coming.
   - [x] Live on 21 November (#92), with Nürburgring Nordschleife and Red Bull Ring. More tracks as the owner records
         them (straight to main, like reference laps).
   - [x] 21 tracks by 5 December 2026, in the US, Canada, Brazil and Europe; 24 by 7 December (Le Mans and two
         Barcelona layouts, recorded with GT7 Recorder); more as the owner records them.
   - [x] **Simpler Time trials and Past trials** (live 8 December, #97): no "Gold target at the finish" box, no
         count of top-rated drivers who have set a time, no projected final entrants; no prediction scorecard on Past
         trials, whose tab now comes after Circuit Experience. Kept, by the owner's choice: the medal table with Safe
         target, the gold-over-time chart, and the past trials list as it was. The predictions still run (At finish).
   - [x] **100 installs on Google Play** (10 December 2026), mostly from Play search; about 3 a day again after a
         slower week, and daily users averaging 4.2 over 28 days, with regular days of 5 to 9 (people come back).
   - [ ] **Next: update the Google Play listing.** The English short and full description were agreed on 12 December
         and the six translations written (`docs/play-listing.md`), for the owner to paste into Play Console. Still
         to do: two new screenshots (Circuit Experience, and a result with the biggest-gain headline), then the
         site's subtitle and description, and the About page (through beta).

1. **Daily races** (live since 3 November 2026): each week's three races (A, B, C) with a reference lap each, to
   record or upload against; free car choice races are flagged, so a different car gets no warning.
   - [ ] Each week: the owner sends the new races and laps (straight to main, like reference laps).
   - [x] Recording from the home laptop works (10 November): a Claude Code session on the laptop, driven remotely
         while the owner plays the replays from the PS Portal, recorded the week's races and pushed them, with last
         week's laps moved to the archive. The steps are in `CLAUDE.md`, for when the owner is away.
   - [x] **The new name in the app** (live with the production release, 15 November): under the icon it's
         **"Laps for GT7"** (the owner, 5 November: the full name is too long for a phone's home screen; the beta app
         is "Laps beta"), while the Play listing and the website use the full name, **"Lap Companion for GT7"** (the
         owner, 4 November: "coach" claims too much). The app's own name (`app_name`, in the `.aab` on the
         android-test release already), the Play listing and the About page, all together. Superficial, so it waits
         for an update with other changes.

2. **Google Play closed test**: live since 30 October 2026 ("Time Trials for GT7", `io.github.gt7timetrials`).
   - [x] Owner: Play developer account approved.
   - [x] Privacy policy page on the website (`site/privacy.html`): the app collects nothing.
   - [x] Store listing: text, icon, feature graphic and screenshots in `docs/play-listing.md` and `docs/play/`.
   - [x] Crib sheet for the Play Console forms: in `docs/play-listing.md`.
   - [x] Play build: targets Android 16 (API 36), as Play requires for new apps. `gt7-timetrials-play.aab` is signed
         with the private upload key (GitHub secrets `UPLOAD_KEYSTORE_BASE64` and `UPLOAD_KEYSTORE_PASSWORD`) and
         published next to the test APK on the android-test release. Google re-signs it (Play App Signing).
   - [x] Closed test with the Google Group `time-trails-gt7-testers`, so testers join themselves and no email
         addresses are collected. First release approved and published on 30 October; the owner installed it from
         Play and checked recording, saving, uploading and Back.
   - [x] How to join on the website (About this app → Android app (test); the tab was called How it works), and a Reddit post asking for testers
         (https://www.reddit.com/r/granturismo/s/WTRsxSB3m2) and on GTPlanet
         (https://www.gtplanet.net/forum/threads/free-time-trial-lap-comparison-android-app.440044/), which is also
         where feedback goes, besides Play's private feedback.
   - [x] Second release (test build 16), approved and published on 31 October: keeps recording when the phone is locked or
         the player switches apps (`RecorderService`, a foreground service of type `connectedDevice`; foreground
         service form filled in with a video). Tested by the owner with the phone locked and the app in the
         background, both from the test APK and from the Play update. The "no data" messages (website and computer recorder) now also mention other telemetry apps
         such as SimHub and Sim Racing Telemetry.
   - [x] 12 testers opted in on 31 October 2026 (one joined the group but hadn't opted in at first). Countries: all.
   - [x] 18 testers opted in by 3 November 2026, 22 later that day, 24 by 4 November, while the Reddit post's new
         views had slowed to a trickle (its upvote ratio rose from about 50% to 62%).
   - [x] Keep 12+ opted in for 14 days in a row, to about **14 November 2026** (aim for a few more as a buffer). Google
         tracks this by itself: progress is on the Play Console Dashboard; nothing to trigger.
   - [x] Keep a note of tester feedback and what changed because of it: Google asks for this when applying for
         production. So far, all on the Reddit thread:
         - **likasumboooowdy (about 26 October, the first Reddit post, before the Play test):** asked whether it could
           be used for license tests ("would have helped a ton on the super licenses… I've got some tricky ones
           left"). The owner added the Super License tab with a gold-medal run for S-1 to S-9 within the week (S-10
           once unlocked); the tester: "Wow thank you!!"
         - **Worried_Bug_538, first post (2 November), after the Barcelona (Elantra) time trial:**
           - What they liked: it separates what you do from what the other driver does well, and the many sectors
             give detail; reading the parameters and section times showed where they lose time; "a really good app",
             "loved the idea".
           - What they found hard: "very advanced… people might get lost", could be more intuitive.
           - Thought each lap needed a restart ("reset the lap for it to count again").
           - Asked for automatic translation, and graphs like GT7's own telemetry.
           - What changed (owner replied, then merged 2 November): a "How to read this" guide and a How to use tab;
             the recording wording says to drive as many laps as you like with no restart; a translation note on
             About (in-app translation is planned); graphs: a speed chart (yours and the reference's) was added to
             each corner's brake and throttle charts on 5 November (#73), more to follow.
         - **Worried_Bug_538, second post:** drove four sessions at Barcelona checking the corner descriptions against
           GT7's own telemetry, and found them accurate ("slowed down 11 m before and accelerated 7 m after to the max",
           the track width at the apex); set 1:51.539. "Absolutely loved the experience." So the detail stays: the
           guide makes it easier to get into instead of cutting it.
           - Asked to compare their best and worst laps together with the WR's: each lap is compared with the WR
             today, with ‹ › to step through laps on a corner; showing several laps at once is planned (item 5).
           - Assumed the app wouldn't update during the test, then asked how to update: the owner told them about the
             new version and linked the Play page with its Update button.
         - **Worried_Bug_538, third post (8 November), after the update post, using the audio cues:** asked what the
           black line that appears from time to time means, what the colours from more to less intense mean, and what
           the two sounds before the "whistle" are ("the whistle is the peak of the curves, right?").
           - The owner replied with screenshots: the brake cue is tock, tock, BEEP, the BEEP where the reference
             brakes and the tocks to give time to react; the "whistle" is the gas chirp, 0.5 s before the reference
             gets back on the throttle (near the apex, not at it); the lift cue is for no gas and no brake; each can
             be heard on the Audio cues tab. The map's colours: green within 3% of the reference's time through a
             section, yellow 3–5%, red more than 5%. The close-ups: the line width is how much brake or throttle,
             yours and the reference's; the dots are your line against the reference's grey line, filled red for
             more brake than the reference and hollow for less, blue the same for the gas.
           - Their answer: the black line at the start of section 3, and a lighter green next to more intense ones
             when everything is green. These are the map's short dark bands, drawn where you lift off the throttle or
             brake while the reference stays flat out (that section's "Lift" tip says how much), and the map fading
             the other sections to about half while one corner is selected. Neither is in the map's legend: worth
             adding both, and on the Audio cues tab when each sound plays (the gas chirp read as the apex).
         - **HomeworkBoth9844 (3 November):** "looks really great", and asked whether daily races could be added. The
           owner first thought reference laps were hard to get for races; the tester pointed out that each daily race
           quickly gets a world's best time whose replay can be downloaded, like a time trial's. The owner agreed, and
           the Daily races tab went live the same day with all three races (A one car, B and C free choice of Gr.3 and
           Gr.4, using the new free car choice flag); the tester said they'd try the app soon.
         - **A Reddit tester (17 November):** liked the time trials, the daily races and consecutive laps ("quite good
           for improvement"). Thought the gas chirp meant full throttle or the apex; it plays half a second before the
           reference starts to apply throttle, so the Audio cues tab now says so ("start squeezing it on, not flat
           out"). Asked for downshift markers on the dots close-up (added: the gear number where each lap shifts
           down; then every gear shift, up or down, at the owner's suggestion, #85). Asked for other languages
           (Spanish first, then Portuguese, French and German): **Spanish done** (17 November, #86), then French,
           Italian, German, Japanese and Simplified Chinese (18 November, #89), none yet checked by a native speaker;
           Portuguese not yet.
   - [x] Before production: lead the Play listing and posts with what the app does: **easy and convenient**,
         for time trials, daily races and licenses. Keep it neutral about who it's for (no "for beginners" or "for
         experts"): people can decide for themselves. The others: GT7's own Data Logger (since November
         2025: laps compared as graphs), Coach Dave Delta (paid, needs a PC), GT Coach (voice coaching with a braking
         countdown, needs a PC or Mac), Backmarker (braking drills with audio cues), Pit Crew Hub, Traces,
         GoTelemetry and dashboards: mostly graphs, and most need a PC or more setup. Audio braking cues aren't unique, so
         don't claim they are. This app's case: just your phone, no setup; a reference lap ready every week for the
         time trials, daily races and license tests; tips in plain words; braking cues calibrated to your speaker or
         headphones; free and private. A line to start from: "The easy way to get faster at GT7 time trials, daily
         races and licenses. Just your phone: a reference lap ready every week, tips in plain words, and audio cues
         for the braking points." For new features: keep the main view simple; more detailed features (graphs,
         comparing several laps) are welcome as long as they don't crowd it. Update `docs/play-listing.md` (short and full
         description) and the production questionnaire's answers. Done 14 November: the new short and full
         description are in `docs/play-listing.md`, to go on the listing with the release.
   - [x] **Applied for production on 14 November 2026**, after the 14 days with 12+ testers. The answers (each at
         most 300 characters) are in `docs/play-listing.md`. Google's review takes up to about a week.
   - [x] **Live on Google Play on 15 November 2026** (submission 7: production with build 36 in 177 countries
         and the rest of the world, the listing renamed Lap Companion for GT7 with the new descriptions and eight
         new screenshots). A first try put build 36 on open testing by mistake; it was withdrawn before review.
         https://play.google.com/store/apps/details?id=io.github.gt7timetrials
   - [x] (was) When approved: create a production release with test build 36 (`gt7-timetrials-play.aab` on the
         android-test release, built 15 November: the name "Laps for GT7" under the icon, and the recorder keeping the
         steering after a slow start), and at the same time rename the listing **Lap Companion for GT7** and paste the
         new short and full description.
   - [x] **The launch post, 20 November 2026** (the week GTA 6 came out), in r/GranTurismo7 and r/granturismo:
         https://www.reddit.com/r/GranTurismo7/comments/1y1dv1v/gta_6_is_out_and_so_is_this_free_app_to_help_with/
         https://www.reddit.com/r/granturismo/s/3JVUETLitj
         Led with what's easy (jump in and record, the world record laps already in, free with no ads or account),
         then Where your time goes, the tips, the charts and audio cues; seven languages; an AI note (built with
         Claude, 50+ hours of the owner's testing and changes from feedback). Screenshots from the owner's Fuji laps.
   - **No more regular posts** (owner, 20 November: not to spam people): a new post on Reddit only for a major new
         feature.
         **Positioning for it** (owner, 16 November: Reddit is getting crowded with similar apps): lead with what's
         easy, and with what's hard to copy, without claiming to be unique: **free** (no account, no ads), **just
         your phone** (no PC or setup), and **this week's reference laps already in** for the time trials, daily
         races and licenses, recorded by the owner each week (most others ask players to find their own comparison
         laps, need a PC, or charge a subscription). The features follow from that: tips in plain words, the charts
         (brake, throttle, steering, speed, wheel lock and spin), audio cues for the braking points.
         - Play figures by 7 November (the day after the update post): 18 monthly active users, 4 on the day.
         - Mention the seven languages ("translated by AI, corrections welcome"): it widens who can use it and
           invites the native-speaker checks the translations need.
   - [x] **The translated Play listing** (owner, 18 November): Spanish, French, Italian, German, Japanese and
         Simplified Chinese, plus the updated English, from `docs/play-listing.md`, in Play Console's Manage
         translations.
   - [ ] Next app update (no hurry): the app's own few English texts (the recording notification, two error messages,
         the sound output names, the file picker title) in the phone's language.

   Website changes (including reference laps) reach the app straight away. Only changes to the app's own code
   (`android/`) need a new `.aab` uploaded to the Play Console; each build's version number goes up by itself.

3. **More graphs like GT7's own telemetry:** closed (owner, 5 December: no more chart details). Steering and gear
   shifts were added (see Done); the charts stay as they are.

4. **Line feedback** (going wide, missing the apex, not using the track at the exit). The close-ups already draw both
   lines; the tips say little about the line itself.
   - Thresholds: how far from the reference line counts as a real difference, given the telemetry's accuracy (the
     position is the car's centre, and the track edges aren't in the data), and the line's effect on time, so only
     differences that cost time are mentioned.
   - Why the line differs: understeer (running wide on entry or mid-corner with the steering wound on, speed too high
     for the grip) or oversteer (the rear stepping out on exit, corrections, throttle lifted), which make the
     reference's line hard to follow. Advice on the cause rather than the line: for example brake earlier or turn in
     slower for understeer, smoother throttle on exit for oversteer. Needs steering and yaw (or speed against
     steering) from the telemetry, compared with the reference's at the same point.

   - [x] **Zoom in anywhere on the track** (live 22 November, #93; the window is 3 s of driving): tap the track itself, not a corner, to see about 100 m
     centred on that point, with the usual close-up and charts (line, pedals, steering, speed) but no tips and no bar.
     Sometimes the difference isn't at a corner: on Tokyo Expressway Central (this week's trial) the sections are
     long (only 4 corners found, two of them over 1 km) and the time goes on the kinks and sweepers between them.
     The owner's best lap there (1:28.143 vs 1:21.752) brakes for 125 m and 95 m where MetalGear9493 is flat out,
     but the corner close-up is around the apex, so the line there can't be seen.
     - Clear what was tapped: the corner numbers stay the way into a corner (with its tips); a tap on the line drops
       a pin and opens a panel headed by the distance ("1,180-1,280 m, in corner 2's section"), styled apart from
       the corner panel. A wide enough touch target on the line, and the pin and corner numbers kept apart.
     - Step along with ‹ › (half a window at a time), and a wider window on fast stretches (about 3 s of driving
       rather than a fixed 100 m) if 100 m turns out too short at 250 km/h.
     - A lift or extra braking tip could open this view at its spot ("show on the track").

5. **Comparing several laps, and your own best lap as a reference.**
   - Show two or more laps against the reference at once, for example your best and worst (asked for by a tester).
   - With several laps recorded, your **best composite lap** (your best section from each lap, put together) as a
     lap of its own, to compare corner by corner. Today Across your laps only gives its time.
   - **Next, a simple step (owner, 6 November):** compare the selected lap with your best composite lap, with the
     same corner-by-corner view and tips ("on your best pass through corner 5 you braked 8 m later"). It shows what
     you already do on your good passes, next to the reference's comparison. Stint Lab (a paid GT7 app) builds its
     exercises on this idea; here it needs no account or history, only the laps in the recording. The engine should
     mostly support it: the composite is stitched from each section's best lap on the reference's distance grid,
     then compared like any lap.
   - Set **your own best lap** (or composite) as the reference, kept on the phone, to compare later laps with.
   - **Audio cues between your best and the WR:** cue points moved part of the way from your own braking points
     towards the WR's (for example 25%, then 50%), so the cues stretch you a step at a time rather than asking for the
     WR's points straight away.

6. **Valid laps.** Spins and crashes are done (#87: speed under half the reference's; the corner says so and the lap
   is left out like a cut lap). Extend the cut-corner check (today: a lap more than 1% and 30 m shorter than the reference is marked
   as a likely cut) to collisions with walls or other cars, and to running off the track, so such laps are flagged
   and left out of Across your laps and the best composite lap.
   - Ground truth first: as far as the community's decoding of GT7's telemetry goes, there's no flag for an invalid
     lap, a penalty or a collision (the flags are things like on track, paused, in gear, rev limiter, ASM and TCS
     active). Check with a recording where the owner deliberately cuts a corner, touches a wall and runs wide,
     looking at every field, including the newer packet formats (sway, heave and surge; wheel speeds), and whether
     the game's own lap time or lap counter behaves differently on an invalidated lap.
   - Without a flag, detect it: a sudden change in speed or direction that braking and steering don't explain (a
     collision); wheel speeds or suspension travel unlike the reference's at the same point (grass, gravel, kerbs);
     the car well off the reference's line where the reference uses the full width.
   - Daily races add their own: the first lap from the grid (a standing start), pit laps (a required tyre change or
     refuel: the pit lane, a stop at zero speed), and laps in traffic. Flag the first two, and leave all three out of
     Across your laps and the best composite lap; traffic is harder (lifting or braking where the reference doesn't,
     with no other explanation) and may only be worth a hint.

7. **How your skills are changing** (owner, 18 November): what's left of the skills build (done: see **Done**). Keep
   each recording's "Where your time goes" on the device (time, event, car, and the four themes as a % of the
   reference's time, so tracks compare) and show how each theme moves over sessions: is braking shrinking, is exit?
   - [ ] Specify with the owner: what's kept (the average over a recording's clean laps, its best lap, or both), where
     (the browser's local storage on the website, the app's own files in the app; nothing uploaded), how it's shown
     (a small trend per theme, overall and per track), and how much history.
   - [ ] Then build it on beta, from the owner's own history in gt7laps first (the recordings since 22 October).
   - [ ] The analysis keeps going in gt7laps (`analysis/report.md`): a noise test (the same replay recorded twice, to
     see how much of the variation is measurement), more laps from the owner and top drivers, and whether a curved
     braking cost (small over-braking nearly free, heavy dragging costly) transfers to top drivers. The models'
     out-of-sample fit is about 0.4-0.5 for braking and exit (the aim was 0.7): good enough to rank what matters,
     not to quote seconds from the model.

## Done

- **GT7 Recorder** (#96, 7 December): the owner's own phone recorder app, not on Google Play, for recording
  replays to update the time trials, daily races, licenses and Circuit Experience (the `android-recorder` release).
- **Super License S-10** (Spa, partly wet): medal times and a gold run, so all ten tests are in.
- **Easier to read** (#95, 23 November): a headline under the lap (the corner with most to gain and where in it,
  with See why); explanations (bars, colours, medal times) open on a first visit and folded after Got it; the corner
  panel shows three tips then More tips, the dots close-up first with the pedals along both lines folded, and the
  distances table folded. Still to consider from the same review: a simpler lap picker (fastest selected, ‹ ›, a
  list on tap), fewer tabs (Past trials and Top drivers as Stats; How to use, About and Settings behind a menu), and
  Try it with a sample lap (in Later).
- **Asking for a Google Play rating** (#94): a paragraph on About, and in the app one line after a third comparison,
  gone for good once tapped.

Kept short; the details are in the pull requests and the git history.

- **Skills that matter most: Where your time goes** (18 November, #87, #88). The analysis of the owner's laps and top
  drivers' replays (gt7laps `analysis/report.md`) found over-braking after the braking point the biggest cost, then
  too little throttle on the way out (worth twice as much per km/h at the exit as at the apex). On the website, each
  lap's gap is split into braking, exit, straight and line with the reference lap's own physics (no fitted numbers;
  the owner's rules: no carry-over before the apex, the reference's way from your speed after it, the start of the lap
  counted as the last corner's, and in a slower section every part counts as time lost). Shown as the average over a
  recording's clean laps, for the chosen lap, and for each corner, whose tips are ordered by it and shown only when
  their theme matters (none within 0.5% of the reference). Also spins and crashes: one line for the corner, the lap
  left out like a cut lap (#87).
- **French, Italian, German, Japanese and Simplified Chinese** (18 November, #89), with every site text, the advice
  included; Automatic picks the phone's language, Settings lists each in its own name. Written by the assistant, not
  yet checked by native speakers (the terms each was least sure of are in the pull request and the session); the
  tests check every language has every text. The Play listing is translated too (`docs/play-listing.md`).
- **Spanish and a Settings tab** (17 November, #86): the whole website, lap comparison included, in Spanish;
  Automatic follows the phone's language. Written by the assistant, not yet checked by a native speaker:
  corrections from testers go into `site/lang/es.js`. The app's own notification text is still English (next app
  update). Also the gas chirp wording and gear shift markers on the dots close-up (#85).
- **Daily races tab** (3 November, #58), with the first week's races: A Dragon Trail - Gardens (one car, holl01),
  B Grand Valley - Highway 1 (Gr.3, Miumiu), C Watkins Glen - Long Course (Gr.4, RTR_STOKIEBEN777); race B checked
  with the owner's lap in another Gr.3 car (no warning). Tabs renamed **Time trials** and **Past trials** (#60); the
  website renamed **Lap Companion for GT7** (5 November), references named by their driver, every driver noted in
  `data/reference_laps/drivers.json`; the first free car choice time trial, Fuji (Gr.3, #71).
- **Audio cues** (app; merged 2 November, #46; in Play build 31, published 2 November): brake, lift and gas cues from
  the reference lap, a checkbox next to Record on this phone, an Audio cues tab (beeps before brake, timing, lift, gas
  and chicane beeps, brake cue up to 0.20 s earlier, gas beep ±0.20 s, both in 0.05 s steps), calibration per audio
  output (starting delays: speaker and wired 0 s, Bluetooth 0.33 s), paused off the reference line. Tested by
  replaying laps and by the owner on track (S-4, S-6, Blue Moon Bay): best for learning braking points.
- **Clarity** (2 November), from a Reddit tester: the "How to read this" guide and the How to use tab; drive as many
  laps as you like; About this app; Check my time removed; difficulty Easy / Medium / Hard / V.hard (TBD before day
  2); the Audio cues tab simplified. A **speed chart** under each corner's brake and throttle charts (5 November,
  #73). **No advice where you're faster** than the reference or within 0.05 s of it, just how much faster or "Close
  to <driver> here" (7 November, #81).
- **"Start here" summary**: built, then dropped in favour of Across your laps (two summaries were too much).
- **Across your laps** (2 November): with 3 or more clean laps, the sections with the most to gain and the least
  consistent ones, the ideal lap's time; the selected corner stays selected when you switch laps.
- **Ready-made recorder for computers** (6 November, #79 and #80): a program for Windows and Apple silicon Macs,
  built by GitHub with PyInstaller onto the `recorder` release (beta's onto `recorder-beta`), besides the Python
  script; unsigned, so the readme explains the first-run warnings. The owner tried it on a real computer (8 November):
  it works.
- **Test review and publishing after green** (8 November, #82): see Regular jobs.
- **Steering, wheelspin and lock-ups** (owner's idea of 10 November, merged 15 November, #83; the owner: "feels right
  relative to my driving"):
  - A **steering chart** after throttle and before speed, in degrees of steering wheel turn, clockwise up, yours and
    the reference's. Turn-in marks (a T badge, then T lines on the chart) were tried and dropped: the line itself
    shows where the turning starts, next to the brake.
  - **Wheelspin**: the driven wheels, read from each lap (front, rear or all: the Elantra at Barcelona is front-wheel
    drive, the Jaguar at Fuji rear), slipping at least 10% and 5 points more than the reference's at the same point
    on the throttle, or traction control cutting in where the reference's doesn't (the owner's Fuji laps: traction
    control on and cutting in after most apexes, AMS__Andrew's never). **Lock-up**: the same under braking, which
    shows full brake while turning in (straight-line threshold braking slows everyone's front wheels 13-19%, so it
    isn't flagged). Bold on the throttle and brake charts ("bold: wheel lock or spin"), hatched on the line
    close-up, and a one-line tip that points at the charts; the lock-up tip replaces "Brake release" there.
  - The line close-up's thickness is the brake from the braking point until the throttle is pressed again, the
    throttle elsewhere (before, a late slowest point hid full throttle); no track-edges note.
  - **Recorders** (computer, and the app from build 36): if GT7 answers the older data format at first, they ask
    again for the one with steering. Blue Moon Bay's and Fuji's references had lost it this way (not the
    controller); Fuji's was replaced by AMS__Andrew's 1:39.912 with steering on 14 November.
  - Not built: tips on how quickly the steering winds on or trail braking beyond the lock-up tip; the chart shows
    them. Understeer and oversteer as causes stay with line feedback (item 4).

## Later, maybe

- **Skills that matter most for you** (owner, 6 November): built (see **Done**); how skills change over time is item 7
  in **Next up**. The laps are kept for it: reference laps in `data/archive/` here, the owner's recordings and top
  drivers' replays in the private `nghiepluu75-alt/gt7laps`.
- **Try it with a sample lap**: a ready-made comparison for new users and Play's reviewers, before they set up
  recording.
- **Progress between sessions**: with recordings kept on the phone, what changed since last time ("gained 0.3 s in
  corner 3"). Would build on item 7's stored history.
- **Automating the weekly recordings** (a separate project, later): today the owner downloads each new time trial's WR
  replay and each daily race's best-time replay, plays it with the recorder running, and sends the CSV. Automating
  it means driving GT7 from a computer through PlayStation Remote Play (for example with an open-source Remote Play
  client), navigating the menus to download and play each replay while recording, and checking the result. Fragile
  (menus change with game updates) and needs an always-on computer and PlayStation; check Sony's terms first.
  Smaller steps that could come sooner: the daily job reminding the owner when a new time trial has no reference
  lap yet, and removing ended events' reference laps and last week's daily races by itself.
- **Drift trials** (owner, 10 December): GT7's online drift events (scored in points, not timed; the first was
  Tsukuba in the Toyota GR86 Drift Car '24, event 15504) are left out of the website for now, because there's no
  logic yet for commenting on a drift run. Adding them would need: a points board instead of lap times, no gold-time
  prediction, and advice built on what scores in a drift (angle, speed, line) rather than lap time.
- **A shareable result card**: one image (track, lap against the reference, the corners to work on) for Reddit or
  Discord.

- Audio cues: spoken feedback after each corner ("braked 12 m early, gas 5 m late"), and track position compared with
  the reference.
- Lap consistency across several laps (lock-up detection: done, see Done).
- Compare any two recordings (for example your own laps against each other).
- Drivers page: country flags and search. Link previews (Open Graph) for posts.
- Snapshot file names use the UTC date, not Melbourne's.

## Regular jobs

- **Once a year** (owner, 8 December 2026; first in December 2027): update the prediction and the top drivers list.
  Run the backtest (`python -m gt7tt backtest`) on the year's finished events to check the prediction still holds
  (its typical error on About: 0.16% after day 1, 0.12% after day 3, 0.08% after day 7) and adjust it if not; review
  the top-rated drivers it counts (the strongest time trial drivers change over a year) and the Top drivers tab; and
  update the numbers quoted on the About page.
- **Tests** run on GitHub on every push to `main` and `beta` (the Tests workflow); a red one means don't merge.
  Reviewed with the owner on 8 November (#82), and filled in where they were thin: Record on this phone on every kind
  of card (time trial, daily race, Super License) in the apps testers have; the audio cues checkboxes turning on and
  off together; a changed cue offset showing in the recording's status line; and the advice for two real laps
  (Barcelona against the WR, the S-1 bronze attempt against the gold run) checked word for word against
  `tests/fixtures/expected_advice.json`. Changing the tips' wording or rules means rewriting that file
  (`UPDATE_ADVICE=1 node tests/test_coach.js`) and showing the owner its diff.
- **Publishing waits for the tests** (since 8 November, #82): the website is published only when the Tests workflow
  passes, from each branch's last commit that passed, so a red push (code or data) never reaches the site; it stays as
  it was until fixed. The site changes a few minutes after a push.
- **Changes:** built on the `beta` branch first and tried on the beta app and https://gt7-timetrials.github.io/beta/
  (see `docs/android.md`); merged into `main` only when the owner says so. Play releases are the owner's call.
  `CLAUDE.md` (added 2 November) tells every Claude Code session to work this way. Exceptions, straight to main:
  data (reference laps, free choice, daily races) and the plan and notes (this file, `docs/play-listing.md`,
  `CLAUDE.md`), which beta picks up when the next beta work starts.
- **Signing keys:** the test and beta APKs use a private test key from the secrets `TEST_KEYSTORE_BASE64` and
  `TEST_KEYSTORE_PASSWORD` (2 November 2026; the old key in the repository is no longer used), the Play bundle the
  upload key. The owner keeps copies of both.

- **New time trial:** the owner sends a CSV of the WR replay. Add it to `data/reference_laps` (it matches the event by
  car and lap time), and note whose lap it is in `data/reference_laps/drivers.json`, so it keeps its driver's name
  after they beat it. The event appears after the next morning's daily update; to show it the same evening, run
  `python -m gt7tt daily` by hand.
- **Free car choice:** when the owner says a time trial lets players choose their car, add its event id (in
  `report.json`) to `data/free_choice.json`. Its comparison then doesn't warn about a different car, and its reference
  lap is matched to it whatever its car (otherwise it must be the record's car), so a reference in an unusual car, or
  a record that moves to another car, doesn't lose it. Data only, so
  straight to main like a reference lap.
- **Daily races:** each week the owner sends the three races (track, car or rule, free choice or not, whose lap) and
  a reference lap for each. First move last week's laps to `data/archive/daily/` (named by week, race and track) and
  add them to `data/archive/index.json`; then replace `data/daily/races.json` and `data/daily/laps/`. Data only, so
  straight to main.
- **Better WR during an event:** the owner sends the new replay CSV. Replace the event's old reference lap with it, moving the old one to the archive.
- **Event ends:** automatic. It leaves Current at the next site build, and the next morning's update adds it to Past
  events with its final top 100. Move its reference lap from `data/reference_laps` to `data/archive/time_trials/`, and add
  it to `data/archive/index.json`.
- **Daily update:** a scheduled Claude Code session runs `python -m gt7tt daily` every morning (Melbourne) and
  pushes to main, which republishes the site once the tests pass.
