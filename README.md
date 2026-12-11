# HOKBENTOTO PHISHING DETECTOR — Android V2

## Build APK with GitHub Actions
1. Upload the **contents** of this folder to the root of the GitHub repository (overwrite the old files).
2. Open **Actions** → **Build Android APK** → **Run workflow**.
3. When the workflow succeeds, download the `PHISHING_DETECTOR_APK_V2` artifact.
4. Extract the artifact ZIP and install `app-debug.apk`.

## V2 changes
- Fixed a startup crash: the previous code cast a panel container to `TextView`, causing `ClassCastException` on launch.
- Added HOKBENTOTO gold/black launcher icon and app label.
- Updated app version to 2.0 and target SDK 34.
- No unnecessary runtime permissions are requested. Internet permission will be added when a real backend is configured.

## Important
This is still a native UI prototype. The START button does not perform a real Google search or phishing scan. A live scanner needs a configured server, an authorized search API, and a verified official-domain allowlist. It does not submit credentials or forms.
