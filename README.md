# Task Manager - Android App

<p align="center">
  <img src="https://img.shields.io/badge/Platform-Android-green.svg" alt="Platform">
  <img src="https://img.shields.io/badge/Language-Kotlin-blue.svg" alt="Language">
  <img src="https://img.shields.io/badge/MinSDK-24-orange.svg" alt="MinSDK">
  <img src="https://img.shields.io/badge/License-MIT-yellow.svg" alt="License">
</p>

A modern, feature-rich Task Manager application built with the latest Android development technologies. This app demonstrates professional Android development practices including **MVVM architecture**, **Jetpack Compose UI**, **Room Database**, and comprehensive testing.

## 📱 Features

- ✅ **Create, Read, Update, Delete (CRUD)** operations for tasks
- 📝 Rich task details with title, description, and priority levels
- 🎯 Filter tasks by status (All, Active, Completed)
- ⚡ Real-time updates using Kotlin Flow
- 🎨 Modern Material Design 3 UI with Jetpack Compose
- 🗄️ Local data persistence with Room Database
- 🔄 Clean MVVM architecture with Repository pattern
- 🧪 Unit and instrumentation tests included
- 🌙 Adaptive theming support
- ♿ Accessible and responsive UI

## 🏗️ Architecture

This app follows **MVVM (Model-View-ViewModel)** architecture pattern with Clean Architecture principles:

```
┌─────────────────────────────────────────┐
│             Presentation Layer          │
│  (Jetpack Compose UI + ViewModels)     │
└──────────────┬──────────────────────────┘
               │
┌──────────────▼──────────────────────────┐
│            Domain Layer                 │
│       (Repository Pattern)              │
└──────────────┬──────────────────────────┘
               │
┌──────────────▼──────────────────────────┐
│             Data Layer                  │
│    (Room Database + Data Models)        │
└─────────────────────────────────────────┘
```

### Project Structure

```
app/src/main/java/com/example/taskmanager/
├── data/
│   ├── Task.kt                    # Task entity
│   ├── TaskDao.kt                 # Room DAO
│   ├── TaskDatabase.kt            # Room database
│   ├── TaskRepository.kt          # Repository pattern
│   └── Converters.kt              # Type converters
├── ui/
│   ├── TaskViewModel.kt           # ViewModel with StateFlow
│   ├── screens/
│   │   ├── TaskListScreen.kt     # Main task list UI
│   │   └── AddEditTaskScreen.kt  # Add/Edit task UI
│   ├── navigation/
│   │   └── Navigation.kt          # Navigation graph
│   └── theme/
│       ├── Color.kt               # Color palette
│       ├── Theme.kt               # Material3 theme
│       └── Type.kt                # Typography
└── MainActivity.kt                # Entry point
```

## 🛠️ Tech Stack

### Core Technologies
- **Kotlin** - Primary programming language
- **Jetpack Compose** - Modern declarative UI framework
- **Material Design 3** - Latest Material Design components

### Architecture Components
- **ViewModel** - Lifecycle-aware state management
- **Room Database** - Local SQLite database abstraction
- **Kotlin Coroutines** - Asynchronous programming
- **StateFlow** - Reactive state management
- **Navigation Compose** - Type-safe navigation

### Testing
- **JUnit4** - Unit testing framework
- **Espresso** - UI testing
- **Coroutines Test** - Testing coroutines
- **Truth** - Fluent assertions library

### Build & Tools
- **Gradle KTS** - Build configuration
- **Android Studio** - Development environment
- **Git** - Version control

## 📦 Dependencies

Key libraries used in this project:

```kotlin
// Jetpack Compose
implementation("androidx.compose.ui:ui")
implementation("androidx.compose.material3:material3")
implementation("androidx.activity:activity-compose:1.8.1")

// Architecture Components
implementation("androidx.lifecycle:lifecycle-viewmodel-compose:2.6.2")
implementation("androidx.navigation:navigation-compose:2.7.5")

// Room Database
implementation("androidx.room:room-runtime:2.6.0")
implementation("androidx.room:room-ktx:2.6.0")
kapt("androidx.room:room-compiler:2.6.0")

// Coroutines
implementation("org.jetbrains.kotlinx:kotlinx-coroutines-android:1.7.3")
```

## 🚀 Getting Started

### Prerequisites
- **Android Studio Flamingo** (2022.2.1) or later
- **JDK 17** or later
- **Android SDK 34**
- **Gradle 8.0+**

### Installation

1. **Clone the repository**
```bash
git clone https://github.com/syedqayem123/task-manager-android.git
cd task-manager-android
```

2. **Open in Android Studio**
   - Launch Android Studio
   - Select "Open an Existing Project"
   - Navigate to the cloned directory and click "OK"

3. **Sync Gradle**
   - Android Studio will automatically prompt you to sync Gradle
   - Click "Sync Now"
   - Wait for the sync to complete

4. **Configure JDK**
   - Go to **File → Project Structure → SDK Location**
   - Ensure Gradle JDK is set to **Java 17** or later
   - Click "Apply" and "OK"

5. **Run the app**
   - Connect an Android device or start an emulator
   - Click the "Run" button (green play icon)
   - Select your device and click "OK"

### Building from Command Line

```bash
# Debug build
./gradlew assembleDebug

# Release build
./gradlew assembleRelease

# Run tests
./gradlew test
./gradlew connectedAndroidTest
```

## 🧪 Testing

The app includes comprehensive unit and instrumentation tests:

```bash
# Run unit tests
./gradlew test

# Run instrumented tests (requires connected device/emulator)
./gradlew connectedAndroidTest

# Generate test coverage report
./gradlew jacocoTestReport
```

### Test Coverage
- ✅ Task data model tests
- ✅ Repository pattern tests
- ✅ ViewModel state management tests
- ✅ Database operations tests

## 📸 Screenshots

| Task List | Add Task | Task Details |
|-----------|----------|--------------|
| ![Screenshot 1](docs/screenshot1.png) | ![Screenshot 2](docs/screenshot2.png) | ![Screenshot 3](docs/screenshot3.png) |

*Note: Add actual screenshots when running the app*

## 🎯 Key Features Demonstrated

This project showcases the following Android development skills:

### 1. **Modern UI Development**
- ✅ Jetpack Compose for declarative UI
- ✅ Material Design 3 components
- ✅ Responsive layouts and adaptive UI
- ✅ Custom theming and styling

### 2. **Architecture & Design Patterns**
- ✅ MVVM architecture
- ✅ Repository pattern
- ✅ Separation of concerns
- ✅ Dependency injection principles

### 3. **Data Persistence**
- ✅ Room Database implementation
- ✅ Type converters for complex data
- ✅ Database migrations
- ✅ CRUD operations

### 4. **Reactive Programming**
- ✅ Kotlin Coroutines for async operations
- ✅ StateFlow for reactive state management
- ✅ Flow operators and transformations

### 5. **Testing**
- ✅ Unit tests with JUnit
- ✅ Fake implementations for testing
- ✅ Coroutines testing
- ✅ Repository and ViewModel tests

### 6. **Best Practices**
- ✅ Kotlin coding conventions
- ✅ Proper resource management
- ✅ Error handling
- ✅ Code documentation
- ✅ Git version control

## 🔄 Future Enhancements

Potential features for future development:

- [ ] **Task Categories** - Organize tasks by category
- [ ] **Due Date Reminders** - Notifications for upcoming tasks
- [ ] **Dark Mode** - Complete dark theme implementation
- [ ] **Search & Sort** - Advanced filtering options
- [ ] **Cloud Sync** - Firebase backend integration
- [ ] **Task Sharing** - Share tasks with other users
- [ ] **Widgets** - Home screen widgets
- [ ] **Statistics** - Task completion analytics
- [ ] **Recurring Tasks** - Support for recurring tasks
- [ ] **Subtasks** - Break down tasks into subtasks

## 📄 License

This project is licensed under the MIT License - see the [LICENSE](LICENSE) file for details.

## 👤 Author

**Syed Qayem Mehdi**
- GitHub: [@syedqayem123](https://github.com/syedqayem123)
- LinkedIn: [Syed Qayem Mehdi](https://linkedin.com/in/syed-qayem-mehdi-7b1541215)
- Email: syedqayem123@gmail.com

## 🙏 Acknowledgments

- Google Android Team for Jetpack libraries
- Material Design Team for design guidelines
- Android Developer Community

## 📚 Learning Resources

If you're learning Android development, here are some helpful resources:

- [Android Developers Guide](https://developer.android.com/guide)
- [Jetpack Compose Documentation](https://developer.android.com/jetpack/compose)
- [Kotlin Documentation](https://kotlinlang.org/docs/home.html)
- [Android Architecture Guide](https://developer.android.com/topic/architecture)

---

<p align="center">
  Made with ❤️ and Kotlin
</p>

<p align="center">
  <sub>Built as a portfolio project to demonstrate Android development skills</sub>
</p>
