plugins {
    alias(libs.plugins.android.application)
    alias(libs.plugins.kotlin.android)
    alias(libs.plugins.kotlin.compose)
    id("com.google.devtools.ksp") version "2.0.21-1.0.28"  // atau 2.0.21-1.0.27 / 2.0.21-1.0.26

}

android {
    namespace = "com.indra.financeapp"
    compileSdk = 36
        composeOptions {
            kotlinCompilerExtensionVersion = "1.5.14"  // Sesuaikan
        }
        buildFeatures {
            compose = true
        }


    defaultConfig {
        applicationId = "com.indra.financeapp"
        minSdk = 26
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
        sourceCompatibility = JavaVersion.VERSION_11
        targetCompatibility = JavaVersion.VERSION_11
    }
    kotlinOptions {
        jvmTarget = "11"
    }
    buildToolsVersion = "36.1.0"
    buildFeatures {
        compose = true
    }
}

dependencies {
    // Gunakan BOM untuk Compose agar versi konsisten
    implementation(platform("androidx.compose:compose-bom:2024.10.00"))  // atau versi terbaru 2025/2026
    implementation("androidx.compose.ui:ui")
    implementation("androidx.compose.ui:ui-graphics")
    implementation("androidx.compose.ui:ui-tooling-preview")
    implementation("androidx.compose.material3:material3")
    implementation("androidx.compose.material3:material3-window-size-class")  // dynamic color

    // Material Components (WAJIB untuk XML theme Material3)
    implementation("com.google.android.material:material:1.12.0")

    // Navigation, Activity, dll.
    implementation("androidx.activity:activity-compose")
    val nav_version = "2.9.7"  // Versi terbaru stabil per Jan/Feb 2026
    implementation("androidx.navigation:navigation-compose:$nav_version")

    // Room (sudah OK)
    val roomVersion = "2.8.4"
    implementation("androidx.room:room-runtime:$roomVersion")
    implementation("androidx.room:room-ktx:$roomVersion")
    ksp("androidx.room:room-compiler:$roomVersion")

    // Lainnya tetap
    implementation("androidx.lifecycle:lifecycle-viewmodel-compose:2.8.0")
    implementation("androidx.lifecycle:lifecycle-runtime-ktx:2.8.0")
    implementation("org.jetbrains.kotlinx:kotlinx-coroutines-android:1.8.0")
    implementation("com.google.code.gson:gson:2.10.1")
    implementation("com.github.PhilJay:MPAndroidChart:v3.1.0")  // pastikan JitPack sudah ditambah di settings.gradle
    // dll.
}