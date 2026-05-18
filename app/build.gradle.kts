import org.jetbrains.kotlin.gradle.dsl.JvmTarget

plugins {

    id("com.android.application")

    id("org.jetbrains.kotlin.android")

    id("com.google.devtools.ksp")

    id("org.jetbrains.kotlin.plugin.compose")
}

android {

    namespace = "com.example.medidores"

    compileSdk = 35

    defaultConfig {

        applicationId = "com.example.medidores"

        minSdk = 24

        targetSdk = 35

        versionCode = 1

        versionName = "1.0"
    }

    buildFeatures {

        compose = true
    }

    compileOptions {

        sourceCompatibility = JavaVersion.VERSION_17

        targetCompatibility = JavaVersion.VERSION_17
    }
}

kotlin {

    compilerOptions {

        jvmTarget.set(JvmTarget.JVM_17)
    }
}

dependencies {

    implementation("androidx.core:core-ktx:1.15.0")

    implementation("androidx.lifecycle:lifecycle-runtime-ktx:2.8.7")

    implementation("androidx.activity:activity-compose:1.10.1")

    implementation("androidx.compose.ui:ui:1.7.6")

    implementation("androidx.compose.ui:ui-graphics:1.7.6")

    implementation("androidx.compose.ui:ui-tooling-preview:1.7.6")

    implementation("androidx.compose.material3:material3:1.3.1")

    implementation("androidx.navigation:navigation-compose:2.8.5")

    implementation("androidx.lifecycle:lifecycle-viewmodel-compose:2.8.7")

    implementation("androidx.compose.material:material-icons-extended:1.7.6")

    implementation("androidx.appcompat:appcompat:1.7.0")

    // ROOM
    implementation("androidx.room:room-runtime:2.6.1")

    implementation("androidx.room:room-ktx:2.6.1")

    ksp("androidx.room:room-compiler:2.6.1")

    debugImplementation("androidx.compose.ui:ui-tooling:1.7.6")
}