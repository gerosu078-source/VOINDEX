
plugins {
    id("com.android.application")
    id("org.jetbrains.kotlin.android")
}

android {
    namespace = "dev.voindex.client"
    compileSdk = 35

    defaultConfig {
        applicationId = "dev.voindex.client"
        minSdk = 23
        targetSdk = 28
        versionCode = 2
        versionName = "0.4.0"
    }

    signingConfigs {
        create("release") {
            storeFile = file("voindex-release.jks")
            storePassword = System.getenv("SIGNING_KEYSTORE_PASSWORD")
            keyAlias = "voindex"
            keyPassword = System.getenv("SIGNING_KEYSTORE_PASSWORD")
        }
    }

    buildTypes {
        getByName("release") {
            signingConfig = signingConfigs.getByName("release")
        }
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }

    kotlinOptions {
        jvmTarget = "17"
    }
}
