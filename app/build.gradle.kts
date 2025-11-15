plugins {
    // The standard Android Application plugin.
    alias(libs.plugins.android.application)

    // FIX: Correctly declare the Google Services plugin using its ID.
    // This plugin is essential for connecting your app to your Firebase project.
    id("com.google.gms.google-services")
}

android {
    namespace = "com.example.firebaseauth"
    compileSdk = 36

    defaultConfig {
        applicationId = "com.example.firebaseauth"
        minSdk = 24
        //noinspection EditedTargetSdkVersion
        targetSdk = 36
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
        sourceCompatibility = JavaVersion.VERSION_1_8
        targetCompatibility = JavaVersion.VERSION_1_8
    }
    // ADDED: buildFeatures block to enable View Binding (optional but highly recommended)
    // This makes interacting with your UI (Buttons, EditTexts, etc.) much safer and easier.
    buildFeatures {
        viewBinding = true
    }
}

dependencies {

    constraints {
        implementation("androidx.activity:activity:1.9.0") {
            because("Version 1.11.0 requires a newer Android Gradle Plugin")
        }
    }
    implementation(libs.appcompat)
    implementation(libs.material)
    implementation(libs.constraintlayout)
    implementation("androidx.activity:activity-ktx:1.9.0")

    // --- START OF FIREBASE DEPENDENCIES ---

    // FIX 1: ADDED the Firebase Bill of Materials (BoM).
    // This is highly recommended. It manages the versions of all Firebase libraries
    // to ensure they are compatible and work correctly together.
    implementation(platform("com.google.firebase:firebase-bom:33.1.1"))

    // FIX 2: DECLARED the Firebase Authentication library.
    // By using the BoM, you don't need to specify a version number here.
    // This is the only dependency you need for email/password authentication.
    implementation("com.google.firebase:firebase-auth")

    // --- END OF FIREBASE DEPENDENCIES ---


    testImplementation(libs.junit)
    androidTestImplementation(libs.ext.junit)
    androidTestImplementation(libs.espresso.core)
}