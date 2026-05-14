plugins {
    alias(libs.plugins.android.application)
}

android {
    namespace = "com.example.lostfoundmap"
    compileSdk = 35

    defaultConfig {
        applicationId = "com.example.lostfoundmap"
        minSdk = 23
        targetSdk = 35
        versionCode = 1
        versionName = "1.0"
    }
}

dependencies {
    implementation("androidx.appcompat:appcompat:1.7.0")
    implementation("androidx.recyclerview:recyclerview:1.3.2")
    implementation("com.google.android.material:material:1.12.0")
    implementation("org.osmdroid:osmdroid-android:6.1.18")
    implementation("com.squareup.okhttp3:okhttp:4.12.0")
}