# Beagle Demo - Server-Driven UI Example

This project demonstrates how to implement Server-Driven UI using Beagle framework with a local backend server.

## Project Structure

```
BeagleDemo/
├── app/                    # Android application
│   ├── src/main/java/com/example/beagledemo/
│   │   ├── BeagleDemoApplication.kt    # Beagle initialization
│   │   ├── BeagleConfig.kt             # Beagle configuration
│   │   └── MainActivity.kt             # Main activity
│   └── build.gradle.kts
├── backend/                # Kotlin/Ktor backend server
│   ├── src/main/kotlin/com/example/backend/
│   │   ├── Application.kt              # Server setup
│   │   └── ScreenRoutes.kt             # API endpoints with JSON UI
│   └── build.gradle.kts
└── README.md
```

## Features Demonstrated

- **Server-Driven UI**: Complete UI rendered from JSON served by backend
- **Dynamic Navigation**: Screen transitions controlled by server
- **Form Handling**: Login form with data binding and validation
- **API Integration**: Form submission and response handling
- **Real-time Updates**: UI changes instantly when server JSON is modified

## How to Run

### 1. Start the Backend Server

```bash
cd backend
./gradlew run
```

The server will start on `http://localhost:8080`

### 2. Run the Android App

1. Open the project in Android Studio
2. Make sure you have an Android emulator running or device connected
3. Run the `app` module

### 3. Test the Flow

1. **Home Screen**: Shows welcome message with navigation buttons
2. **Login Screen**: Enter any email/password and submit
3. **Dashboard**: Success screen after login
4. **Navigation**: Use buttons to navigate between screens

## Server Endpoints

- `GET /screens/home` - Returns home screen JSON
- `GET /screens/login` - Returns login screen JSON  
- `GET /screens/dashboard` - Returns dashboard screen JSON
- `POST /api/login` - Handles login form submission

## Key Concepts Demonstrated

### 1. JSON-to-Native UI
```json
{
  "_beagleComponent_": "beagle:button",
  "text": "Login",
  "onPress": [
    {
      "_beagleAction_": "beagle:navigate",
      "route": { "url": "/screens/dashboard" }
    }
  ]
}
```

### 2. Data Binding
```json
{
  "_beagleComponent_": "beagle:textInput",
  "value": "@{loginContext.email}",
  "onChange": [
    {
      "_beagleAction_": "beagle:setContext",
      "contextId": "loginContext",
      "path": "email", 
      "value": "@{onChange.value}"
    }
  ]
}
```

### 3. API Integration
```json
{
  "_beagleAction_": "beagle:sendRequest",
  "url": "/api/login",
  "method": "POST",
  "data": {
    "email": "@{loginContext.email}",
    "password": "@{loginContext.password}"
  }
}
```

## Modifying UI

To see the power of Server-Driven UI:

1. Edit the JSON in `backend/src/main/kotlin/com/example/backend/ScreenRoutes.kt`
2. Restart the backend server
3. Refresh the app - UI changes appear immediately without app rebuild!

## Network Configuration

The Android app is configured to connect to `http://10.0.2.2:8080` which is the localhost from Android emulator perspective. For physical devices, update the `baseUrl` in `BeagleConfig.kt` to your machine's IP address.