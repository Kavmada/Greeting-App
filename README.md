# 🌷 Greeting App

A simple and interactive Android application that allows users to enter their names and receive personalized greetings accompanied by beautiful fireworks animations.

The application is developed using **Java and XML in Android Studio**, with a flower-themed user interface designed to provide a pleasant user experience.

---

## 📱 Application Overview

Greeting App is a beginner-friendly Android application that demonstrates fundamental Android development concepts, including user input handling, event listeners, input validation, UI components, and animations.

Users can enter their names and tap the greeting button to display a personalized welcome message. The application automatically closes the keyboard and plays a fireworks animation when a valid name is submitted.

---

## ✨ Features

- **Personalized Greetings** – Displays a greeting using the user's first name.
- **User Input** – Allows users to enter their full names.
- **Input Validation** – Prevents empty name submissions and displays an error message.
- **Automatic Keyboard Dismissal** – Automatically closes the keyboard after submitting a valid name.
- **Fireworks Animation** – Displays a fireworks animation when the greeting is generated.
- **Animation Speed Control** – Allows the fireworks animation to play at a slower speed.
- **Flower-Themed Interface** – Provides a simple and visually appealing user interface.

---

## 🛠️ Technologies Used

| Technology        | Purpose                                 |
| ----------------- | --------------------------------------- |
| Java              | Application logic and event handling    |
| XML               | Designing the application interface     |
| Android Studio    | Android application development         |
| Material Design 3 | Application theme and UI styling        |
| Lottie Animation  | Fireworks animation                     |
| Gradle            | Project build and dependency management |

### Libraries and Dependencies

- **Lottie Android – 6.7.1**: Used to display the fireworks animation.

---

## 🎨 User Interface

The application uses a clean, flower-themed design with a light background, personalized greeting messages, and a purple greeting button.


### Screenshots

| Main Screen | Name Entered | Greeting Screen |
|---|---|---|
| ![Main Screen](screenshots/main_screen.jpg) | ![Name Entered](screenshots/name_enter_screen.jpg) | ![Greeting Screen](screenshots/greeting_screen.jpg) |

---

## 📂 Project Structure

```text
GreetingApp/
│
├── app/
│   └── src/
│       └── main/
│           │
│           ├── java/
│           │   └── com/
│           │       └── koda/
│           │           └── greetingapp/
│           │               └── MainActivity.java
│           │
│           ├── res/
│           │   ├── drawable/
│           │   │   └── greeting_bouquet.png
│           │   │
│           │   ├── layout/
│           │   │   └── activity_main.xml
│           │   │
│           │   ├── mipmap-hdpi/
│           │   ├── mipmap-mdpi/
│           │   ├── mipmap-xhdpi/
│           │   ├── mipmap-xxhdpi/
│           │   ├── mipmap-xxxhdpi/
│           │   │
│           │   ├── raw/
│           │   │   └── fireworks.json
│           │   │
│           │   └── values/
│           │       ├── colors.xml
│           │       ├── strings.xml
│           │       └── themes.xml
│           │
│           └── AndroidManifest.xml
│
├── gradle/
│
├── .gitignore
├── build.gradle.kts
├── settings.gradle.kts
├── gradle.properties
├── gradlew
└── gradlew.bat
```

---

## ⚙️ Installation and Setup

Follow these steps to run the application on your computer.

### Prerequisites

- Android Studio
- Java Development Kit (JDK) compatible with the project configuration
- Android Emulator or a physical Android device

### Steps

1. Clone the repository:

   ```bash
   git clone https://github.com/Kavmada/Greeting-App.git
   ```

2. Open Android Studio.

3. Select **Open** and choose the cloned `GreetingApp` project folder.

4. Allow Android Studio to synchronize the Gradle project and download the required dependencies.

5. Start an Android Emulator or connect an Android device with USB debugging enabled.

6. Click the **Run** button in Android Studio to build and launch the application.

---

## ▶️ How to Use

1. Launch the Greeting App.
2. Enter your name in the input field.
3. Tap the **Say Hello** button.
4. The keyboard automatically closes.
5. The application extracts your first name and displays a personalized greeting.
6. Enjoy the fireworks animation!

### Example

**Input:**

```text
abc defg
```

**Output:**

```text
       Hello, abc!
💐 Have a beautiful day! 💐
```

---

## 🧩 Key Android Concepts Demonstrated

This project provides practical experience with the following Android development concepts:

- Android Activity and `onCreate()` lifecycle method.
- XML layouts and UI components.
- Connecting XML views with Java using `findViewById()`.
- Handling button click events using `setOnClickListener()`.
- Retrieving and processing user input.
- Input validation and Toast messages.
- Managing the Android soft keyboard.
- Displaying animations using the Lottie library.
- Using Android resources such as strings, colors, drawables, and raw files.
- Managing project dependencies using Gradle.

---

## 👨‍💻 Author

Developed as a personal Android development learning project.

**Project Name:** Greeting App
**Package Name:** `com.koda.greetingapp`
**Platform:** Android

---

## 📄 License

This project is intended for educational and learning purposes.
