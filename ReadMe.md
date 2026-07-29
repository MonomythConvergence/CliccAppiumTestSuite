# CliccAppiumTestSuite

## Outline:
This project leverages Appium combined with Selenium/JUnit code to facilitate AQA tests on 
a pre-existing compiled apk emulated via Android Studio - a color-matching game Click_Switch (called
Clicc in internal files which served as this project's namesake)

## Disclaimers:
An AQA project using Appium to run tests on an open-source APK (https://github.com/cuadratico/Click_Switch/
available under MIT license)
The main package files are sourced from a template and kept in to facilitate use of Android Studio's emulator.

## Current functionality:
1. Startup Test: A test suite for confirming the correct behavior of the popup that appears on first
launch - persistence on subsequent app launches or lack of such based on various dismissal methods.
2. Happy-path/Smoke Test: A multistep setup that emulates a user scenario via consecutive tests.

## Launch instructions: 
1. Open the project in Android Studio
2. Start the emulator via the project's stub application ("app" in Run dropdown menu)
3. Run the Appium server via "appium" command in cmd 
(install first if not present on the system: npm install -g appium)
4. You can now run the tests either via Run dropdown menu or via terminal commands 
(both the emulator and the Appium Server need to keep running in the background)

## Stack:
- **Language**: Kotlin
- **Framework**: Appium/Java-client + JUnit 5
- **Build Tool**: Gradle
- **Testing Approach**: Page Object Model (POM), session management
- **Documentation**: Javadocs
- **Reports**: Allure
- **Emulator**: Android Studio
- **Apk UI inspection tool**: Appium Inspector

## External dependencies:
- **Appium Server**: [https://appium.io](https://appium.io)

## Features under consideration:

1. More test suites (Main menu options menu,various game modes).
2. Expanding the Happy-path scenario.
3. Adding concise visual instructions the stub app using Compose.

