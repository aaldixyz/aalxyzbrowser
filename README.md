# aalxyzbroswer (starter v0.1.0)

Starter Android project: dashboard with 10 named profiles and a basic WebView.

## Important current limitations
- This first build is a UI/browser foundation. The 10 profile entries are not yet isolated browser data stores: cookies and site storage are shared in this MVP.
- Firebase/cloud sync is not connected yet. Do not store passwords, session cookies, or authentication tokens in cloud storage.
- Do not use this build for sensitive accounts until profile isolation and security review are implemented.

## Build
Push this project to GitHub. The included GitHub Actions workflow builds a debug APK on every push to `main` or manually from Actions.
Artifact: `aalxyzbroswer-debug-apk`.

## Next milestones
1. Implement genuinely isolated browser profiles using supported Android WebView profile APIs or separate Android processes, after checking device WebView support.
2. Add secure local profile settings.
3. Add Firebase Authentication + Firestore for non-secret settings/backup, with security rules.
4. Test memory use and compatibility on the target Android device.
