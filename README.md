# Pixel Screen Off

A minimal, one-tap Android app that turns off and locks the display immediately—just like pressing the physical Power button—while keeping Fingerprint unlock working.

## Features
- **True Screen Off:** Uses `AccessibilityService.GLOBAL_ACTION_LOCK_SCREEN` to turn the display completely off and lock the phone.
- **Zero Flash / No Recents:** Uses a transparent, no-animation launcher activity that exits cleanly before sleeping the display.
- **Fingerprint Friendly:** Unlocks normally with your fingerprint sensor.
- **Quick Settings Shortcut:** Long-press the app icon → **Settings** to open the setup screen anytime.

## Download
Download the latest APK from the **[Releases](https://github.com/shakib-diu-436/pixel-screen-off/releases)** page.

## Setup on Android
1. Install and open **Screen Off**.
2. Tap **Enable Accessibility Service** and turn on **One-Tap Screen Off**.
   - *Note for Android 13+:* If Accessibility says *"Restricted setting"*, open **App Info → ⋮ (top right) → Allow restricted settings** first.
3. Tap the **Screen Off** icon on your home screen anytime to turn the display off immediately.

## Build from Source
```bash
./gradlew assembleDebug
```
