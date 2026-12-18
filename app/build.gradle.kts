
plugins {
    id("com.android.application")
    id("org.jetbrains.kotlin.android")
}

android {
    namespace = "com.phoenix.studio"
    compileSdk = 35

    defaultConfig {
        applicationId = "com.phoenix.studio"
        minSdk = 23
        targetSdk = 35
        versionCode = 1
        versionName = "0.1 Alpha"
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }

    kotlinOptions {
        jvmTarget = "17"
    }
}
