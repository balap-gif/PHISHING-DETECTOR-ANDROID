# PHISHING DETECTOR — Android starter project

This repository builds an installable Android APK using GitHub Actions (no Android Studio required on the user's laptop).

## Build APK on GitHub
1. Create a new GitHub repository named `PHISHING-DETECTOR-ANDROID`.
2. Upload the contents of this folder to the repository root (not the containing folder itself).
3. Open **Actions**. If prompted, enable workflows.
4. Select **Build Android APK** and click **Run workflow** (or push to `main`).
5. Open the completed workflow run, scroll to **Artifacts**, and download `PHISHING_DETECTOR_APK`.
6. Extract the ZIP artifact and install `app-debug.apk` on Android. Android may ask permission to install unknown apps for the browser/file manager used.

## Important current limitation
This is an installable native UI starter. The START button currently displays a setup notice; it does **not** query Google or scan websites yet. A real scanner requires a server-side service, an authorized search API, a verified official-domain allowlist, safe redirect inspection, and screenshot storage. Do not treat this prototype as a phishing verdict tool.

The app is designed to support defensive brand-abuse monitoring. It must not submit login forms, collect credentials, or bypass access controls on inspected sites.
