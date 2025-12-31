# BeagleDemo - Server-Driven UI Android Project

## Project Overview
This is an Android project that demonstrates both custom and official Beagle Server-Driven UI implementation using Jetpack Compose. The project showcases how UI components can be dynamically rendered from JSON received from a backend server.

## Tech Stack
- **Android SDK**: Target API 34, Min API 21
- **Jetpack Compose**: Modern Android UI toolkit
- **Beagle Framework**: Official Server-Driven UI framework by ZupIT
- **Kotlin**: Primary programming language
- **Gradle Kotlin DSL**: Build configuration
- **OkHttp + Retrofit**: Networking
- **Gson**: JSON parsing

## Official Beagle Dependencies
```kotlin
// Beagle core dependencies
implementation("br.com.zup.beagle:framework:2.1.0")
implementation("br.com.zup.beagle:android:2.1.2")
kapt("br.com.zup.beagle:android-processor:2.1.2")
```

## Project Structure
```
app/src/main/java/com/example/beagledemo/
├── BeagleApplication.kt        # Application class with Beagle SDK initialization
├── BeagleConfig.kt            # Beagle configuration and HTTP client factory
├── AppDesignSystem.kt         # Design system for styling Beagle components
├── MainActivity.kt            # Main activity using Jetpack Compose
├── ServerDrivenApp.kt         # Custom Server-Driven UI implementation (demo)
└── LocalScreenData.kt         # Local JSON data for testing
```

## Key Configuration Files

### BeagleApplication.kt
- Initializes Beagle SDK on app startup
- Configures BeagleConfig, DesignSystem, HttpClientFactory
- Sets environment to DEBUG mode

### BeagleConfig.kt
- Base URL: `http://10.0.2.2:8080` (Android emulator localhost)
- Cache enabled with 5-minute max age
- Uses default HTTP client

### AppDesignSystem.kt
- Custom styles for buttons, text, and text inputs
- Maps style names to Android resource styles

## Styles and Theming
Located in `app/src/main/res/values/styles.xml`:
- **ButtonPrimary**: Material button with purple background
- **ButtonSecondary**: Outlined button with purple border
- **TextTitle**: Bold 24sp text for titles
- **TextSubtitle**: Regular 18sp text for subtitles
- **TextBody**: Regular 14sp text for body content
- **TextInputDefault**: Outlined text input with purple accent

## Build Commands
```bash
# Build debug APK
./gradlew assembleDebug

# Clean build
./gradlew clean build

# Run all tests
./gradlew test
```

## Server-Driven UI Concept
Server-Driven UI allows the backend to control the mobile app's interface by sending JSON that describes the UI structure:

1. **Backend** sends JSON describing UI components
2. **Mobile app** parses JSON and renders native UI components
3. **Dynamic updates** without app store releases
4. **Cross-platform** consistency between iOS and Android

## Example JSON Structure
```json
{
  "type": "screen",
  "title": "Login Screen",
  "children": [
    {
      "type": "text",
      "text": "Welcome Back!",
      "style": {
        "fontSize": 24,
        "color": "#2196F3",
        "textAlign": "center"
      }
    },
    {
      "type": "input",
      "placeholder": "Email",
      "inputType": "email"
    },
    {
      "type": "button",
      "text": "Login",
      "action": {
        "type": "navigate",
        "screen": "success"
      }
    }
  ]
}
```

## Development Notes

### Branch Structure
- **main**: Custom Server-Driven UI implementation for demo
- **feature/full-beagle-implementation**: Official Beagle framework integration

### Android Manifest
- Application class set to `BeagleApplication`
- Internet permission enabled
- Clear text traffic allowed for local development
- Uses custom theme `Theme.BeagleDemo`

### Networking Configuration
- Base URL configured for Android emulator
- HTTP client supports both HTTP and HTTPS
- Retrofit + Gson for API communication
- OkHttp for low-level HTTP operations

## Testing
The project includes both unit tests and instrumented tests:
- **Unit tests**: `app/src/test/`
- **Instrumented tests**: `app/src/androidTest/`

## Known Issues & Solutions

### Build Issues
1. **Beagle Dependencies**: Use exact versions listed above
2. **Style Resources**: Custom styles instead of Material3 references
3. **KAPT**: Kotlin annotation processing required for Beagle

### Network Issues
1. **Emulator**: Use `10.0.2.2` instead of `localhost`
2. **Device**: Use computer's actual IP address
3. **HTTPS**: Configure network security for development

## Future Enhancements
1. Add more complex UI components
2. Implement real backend integration
3. Add navigation between screens
4. Include form validation
5. Add offline caching
6. Implement push notifications for UI updates

## Resources
- [Beagle Documentation](https://docs.usebeagle.io/)
- [ZupIT Beagle GitHub](https://github.com/ZupIT/beagle-android)
- [Server-Driven UI Concepts](https://martinfowler.com/articles/serverDrivenUI.html)
- [Jetpack Compose Documentation](https://developer.android.com/jetpack/compose)