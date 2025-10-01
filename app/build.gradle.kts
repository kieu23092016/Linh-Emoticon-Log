
plugins {
    id("com.android.application")
    id("org.jetbrains.kotlin.android")       // <-- THIS makes kotlinOptions available
    id("com.google.dagger.hilt.android")
}

android {
    namespace = "com.example.lvle_emotilog"
    compileSdk = 34

    defaultConfig {
        applicationId = "com.example.lvle_emotilog"
        minSdk = 24
        targetSdk = 34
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
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }
    kotlinOptions { jvmTarget = "17" }       // now resolves correctly
    buildFeatures { viewBinding = true }
}

dependencies {
    // Hilt (Java: annotationProcessor; Kotlin: use kapt instead)
    implementation("com.google.dagger:hilt-android:2.48")
    annotationProcessor("com.google.dagger:hilt-compiler:2.48")

    implementation("com.github.PhilJay:MPAndroidChart:v3.1.0")


    implementation("androidx.room:room-runtime:2.6.1")
    annotationProcessor("androidx.room:room-compiler:2.6.1")

    implementation("androidx.work:work-runtime:2.9.0")

    // your other deps (either libs.* if you use a catalog, or raw coords)
    implementation("androidx.appcompat:appcompat:1.7.0")
    implementation("com.google.android.material:material:1.12.0")
    implementation("androidx.activity:activity-ktx:1.9.2")
    implementation("androidx.constraintlayout:constraintlayout:2.1.4")
    testImplementation("junit:junit:4.13.2")
    androidTestImplementation("androidx.test.ext:junit:1.2.1")
    androidTestImplementation("androidx.test.espresso:espresso-core:3.6.1")
}
