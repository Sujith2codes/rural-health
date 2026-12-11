**# Rural Health Connect (Android / Java)

A local-storage Android demonstration app for rural health tracking.

## Included
- Manual blood pressure entry (systolic, diastolic, pulse)
- Manual blood sugar entry (fasting / after meal, mg/dL)
- Local SQLite persistence (records remain after closing/reopening the app)
- PDF/JPG/PNG report import using Android document picker; files copied into app-private storage
- Reading history and simple trend charts
- UI language selection: English, Kannada, Hindi, Telugu, Tamil
- Sample BP and sugar readings automatically inserted on first install

## Open in Android Studio
1. Unzip this folder.
2. Android Studio -> Open -> select the `RuralHealthConnect` folder.
3. Allow Gradle sync. Use JDK 17 (Android Studio bundled JDK is suitable).
4. If prompted, install Android SDK Platform 35 and Build Tools.
5. Select an emulator or Android phone, then press Run.

No extra libraries, API keys, or internet permission are required.

## Demo steps
1. Launch the app. Sample BP and sugar values appear on the dashboard.
2. Choose a language from the language selector.
3. Add a BP reading, e.g. 120 / 80 and pulse 72.
4. Add fasting sugar, e.g. 95 mg/dL, or after-meal sugar, e.g. 140 mg/dL.
5. Tap Upload report and choose a PDF, JPG, or PNG from the device.
6. Open History to view saved readings and uploaded files.
7. Open Graphs to view trends.

## Important limitations
- This is a student demonstration, not a certified medical device or diagnostic system.
- It does not automatically read values from uploaded reports. For the demo, upload the report and enter the relevant values manually.
- The database and report files are private to this app installation on this device. They are not synchronized to another phone and can be lost if app data is cleared or the app is uninstalled.
- The simplified high BP notice is only a safety prompt. Clinical interpretation depends on repeat measurements, symptoms, age, pregnancy status, medicines and clinician assessment. Sugar interpretation depends on whether the sample was fasting, post-meal or random and on laboratory context.
- The app is not password protected and should only use synthetic/demo patient data until authentication, encryption, backup, consent and privacy controls are implemented.**
