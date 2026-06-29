# CliccAppiumTestSuite

## Outline:
An AQA project using Appium to run tests on an open-source APK (https://github.com/cuadratico/Click_Switch/
available under MIT license)
Th
/main package files are sourced from a template and kept to facilitate use of Android Studio's emulator

## Stack:

- **Language**: Java
- **Framework**: Appium/Java-client + JUnit 5
- **Build Tool**: Gradle (assumed)
- **Testing Approach**: Page Object Model (POM), parameterized tests, session management
- **Emulator**: Android Studio

## External dependencies:
WIP

## Todo list:
Amend ReadMe to include:

    Setup details (e.g. Project uses global Appium server settings, list versions of Inspector/Server external 
    setup)

    Architectural decisions (test apk kept in a separate root-level package to avoid being bundled 
    into the project on compile, Java-esque class structure as per industry standards ("open" 
    base classes))

    Instructions for running the project (launch appium server → launch emulator → launch tests)

Add allure to gitignore

Add conditional testing (no point testing "easy" game screen if initial test fails to assert that 
the screen is correct.)

Consider removal of config.properties parameterization approach 

Consider adding concise visual instructions to Android's part of the project in /main (could use the 
opportunity to practice Compose animations and liquid glass UI if I feel like it)

