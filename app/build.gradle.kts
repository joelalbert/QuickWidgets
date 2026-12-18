plugins {
    // No kotlin-android plugin: AGP 9 compiles Kotlin itself (built-in Kotlin).
    id("com.android.application")
}

android {
    namespace = "com.quickwidgets.app"
    compileSdk = 36

    defaultConfig {
        applicationId = "com.quickwidgets.app"
        minSdk = 26
        targetSdk = 35
        versionCode = 1
        versionName = "1.0"
    }

    buildTypes {
        release {
            isMinifyEnabled = false
            // Signed with the debug key so the APK installs directly.
            // Swap for a real keystore if you ever publish this.
            signingConfig = signingConfigs.getByName("debug")
        }
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }
}
