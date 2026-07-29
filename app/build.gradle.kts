plugins {
    alias(libs.plugins.android.application)
    alias(libs.plugins.kotlin.compose)
}

android {
    namespace = "ru.monomyth.CliccAppiumTestSuite"
    compileSdk {
        version = release(36) {
            minorApiLevel = 1
        }
    }

    testOptions {
        unitTests.all { it.useJUnitPlatform() }
    }

    defaultConfig {
        applicationId = "ru.monomyth.CliccAppiumTestSuite"
        minSdk = 24
        targetSdk = 37
        versionCode = 1
        versionName = "1.0"

        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
    }

    buildTypes {
        release {
            isMinifyEnabled = false
            proguardFiles(
                getDefaultProguardFile("proguard-android-optimize.txt"),
                "proguard-rules.pro"
            )
        }
    }
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_11
        targetCompatibility = JavaVersion.VERSION_11
    }
    buildFeatures {
        compose = true
    }
}

dependencies {
    //core
    implementation(platform(libs.androidx.compose.bom))
    implementation(libs.androidx.activity.compose)
    implementation(libs.androidx.compose.material3)
    implementation(libs.androidx.compose.ui)
//    implementation(libs.androidx.compose.ui.graphics) // todo check if needed after adding an instruction compose screen
    implementation(libs.androidx.compose.ui.tooling.preview)
//    implementation(libs.androidx.core.ktx) // todo check if needed
//    androidTestImplementation(platform(libs.androidx.compose.bom)) // todo check if needed
//    androidTestImplementation(libs.androidx.compose.ui.test.junit4) // todo check if needed
    debugImplementation(libs.androidx.compose.ui.test.manifest)
    debugImplementation(libs.androidx.compose.ui.tooling)
    //testing
    testImplementation(libs.allure.junit5)
    testImplementation(libs.junit.params)
    testImplementation(libs.junit.jupiter)
    testImplementation(libs.assertj)
    testImplementation(libs.appium.java.client)
    testRuntimeOnly(libs.junit.jupiter.engine)
}