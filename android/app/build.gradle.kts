plugins {
    id("com.android.application")
    id("kotlin-android")
    id("com.google.gms.google-services") // Firebase and Google services
    id("dev.flutter.flutter-gradle-plugin") // Flutter integration
}

android {
    namespace = "com.example.iot_proj"
    compileSdk = flutter.compileSdkVersion

    // ✅ Specify working NDK version (ensure it's installed)
    ndkVersion = "29.0.13113456"

    defaultConfig {
        applicationId = "com.example.iot_proj"
        minSdk = 23 // ✅ Meets requirements for firebase_auth
        targetSdk = flutter.targetSdkVersion
        versionCode = flutter.versionCode
        versionName = flutter.versionName
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_11
        targetCompatibility = JavaVersion.VERSION_11
    }

    kotlinOptions {
        jvmTarget = "11"
    }

    buildTypes {
        getByName("release") {
            // TODO: Replace with proper release signingConfig when needed
            signingConfig = signingConfigs.getByName("debug")
            isMinifyEnabled = false
            isShrinkResources = false
            proguardFiles(getDefaultProguardFile("proguard-android-optimize.txt"), "proguard-rules.pro")
        }
    }
}

flutter {
    source = "../.."
}

dependencies {
    // ✅ Use Firebase BoM to manage versions
    implementation(platform("com.google.firebase:firebase-bom:33.14.0"))

    // ✅ Firebase Analytics (safe with BoM)
    implementation("com.google.firebase:firebase-analytics")

    // 🔁 Uncomment and add Firebase services as needed:
    // implementation("com.google.firebase:firebase-auth")
    // implementation("com.google.firebase:firebase-firestore")
    // implementation("com.google.firebase:firebase-database")
    // implementation("com.google.firebase:firebase-storage")
}
