# MyAndroidApp

A simple Android application built with Kotlin and Android Studio.

## Features

- Modern Android app structure using Kotlin
- Material Design components
- Simple interactive UI with button click counter
- Built with Android SDK 34
- Minimum SDK 24 (Android 7.0)

## Project Structure

```
MyAndroidApp/
├── app/
│   ├── src/
│   │   └── main/
│   │       ├── java/com/example/myandroidapp/
│   │       │   └── MainActivity.kt
│   │       ├── res/
│   │       │   ├── layout/
│   │       │   │   └── activity_main.xml
│   │       │   ├── values/
│   │       │   │   ├── colors.xml
│   │       │   │   ├── strings.xml
│   │       │   │   └── themes.xml
│   │       │   └── xml/
│   │       └── AndroidManifest.xml
│   ├── build.gradle.kts
│   └── proguard-rules.pro
├── build.gradle.kts
├── settings.gradle.kts
└── gradle.properties
```

## Requirements

- Android Studio Flamingo (2022.2.1) or later
- JDK 8 or later
- Android SDK 34
- Gradle 8.0+

## Getting Started

1. **Clone or download this project**

2. **Open in Android Studio**
   - Launch Android Studio
   - Select "Open an Existing Project"
   - Navigate to the project directory and click "OK"

3. **Sync Gradle**
   - Android Studio will automatically prompt you to sync Gradle
   - Click "Sync Now" if prompted
   - Wait for the sync to complete

4. **Run the app**
   - Connect an Android device or start an emulator
   - Click the "Run" button (green play icon) in Android Studio
   - Select your device and click "OK"

## What the App Does

This is a simple starter app that demonstrates:
- Basic Android Activity
- Button click handling
- TextView updates
- Material Design theming
- ConstraintLayout usage

The app displays a welcome message and a button. Each time you click the button, it updates the text to show how many times it has been clicked.

## App Icon

The app currently uses a simple Android robot icon as a placeholder. This is a vector drawable that works on all Android versions.

**To customize the app icon:**
1. Use [Android Asset Studio](https://romannurik.github.io/AndroidAssetStudio/icons-launcher.html) to generate proper icons
2. Or use Android Studio's built-in Image Asset tool: **Right-click `res` → New → Image Asset**
3. Replace the existing `ic_launcher` resources with your custom icons

## Customization

### Change App Name
Edit `app/src/main/res/values/strings.xml`:
```xml
<string name="app_name">YourAppName</string>
```

### Change Package Name
1. Update the namespace in `app/build.gradle.kts`
2. Update the applicationId in `app/build.gradle.kts`
3. Refactor the package in Android Studio (right-click on package → Refactor → Rename)

### Change Colors
Edit `app/src/main/res/values/colors.xml` to customize your app's color scheme.

## Building for Release

1. **Generate a signed APK**
   - Build → Generate Signed Bundle/APK
   - Follow the wizard to create a keystore and sign your app

2. **Build from command line**
   ```bash
   ./gradlew assembleRelease
   ```

## License

This is a starter template - feel free to use it for your own projects!

## Next Steps

Consider adding:
- More activities/screens
- Navigation component
- ViewModel and LiveData
- Room database
- Retrofit for API calls
- Jetpack Compose for modern UI

