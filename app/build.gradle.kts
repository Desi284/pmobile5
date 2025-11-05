plugins {
    alias(libs.plugins.android.application)
    alias(libs.plugins.kotlin.android)
    id("kotlin-kapt") // <-- TAMBAHAN: Wajib untuk Room
    id("kotlin-parcelize")
}

android {
    namespace = "com.dsy.pmobile5"
    compileSdk = 34 // <-- DIBALIKIN LAGI KE 36

    defaultConfig {
        applicationId = "com.dsy.pmobile5"
        minSdk = 24
        targetSdk = 34 // <-- DIBALIKIN LAGI KE 36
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

    // <-- TAMBAHAN: Untuk mengaktifkan ViewBinding
    buildFeatures {
        viewBinding = true
    }
}

dependencies {
    // Dependensi bawaan Anda
    implementation(libs.androidx.core.ktx)
    implementation(libs.androidx.appcompat)
    implementation(libs.material) // Sudah termasuk Material Design
    implementation(libs.androidx.activity)
    implementation(libs.androidx.constraintlayout)
    testImplementation(libs.junit)
    androidTestImplementation(libs.androidx.junit)
    androidTestImplementation(libs.androidx.espresso.core)

    // --- TAMBAHAN UNTUK TUGAS RECYCLERVIEW ---

    // Room Database (Untuk menyimpan data Postingan)
    val room_version = "2.6.1"
    implementation("androidx.room:room-runtime:$room_version")
    kapt("androidx.room:room-compiler:$room_version")
    implementation("androidx.room:room-ktx:$room_version")

    // ViewModel dan LiveData (Untuk mengelola data list)
    val lifecycle_version = "2.7.0"
    implementation("androidx.lifecycle:lifecycle-viewmodel-ktx:$lifecycle_version")
    implementation("androidx.lifecycle:lifecycle-livedata-ktx:$lifecycle_version")

    // Coroutines
    implementation("org.jetbrains.kotlinx:kotlinx-coroutines-android:1.7.3")

    // RecyclerView (INTI TUGAS)
    implementation("androidx.recyclerview:recyclerview:1.3.2")

    // Coil (Untuk memuat gambar dari galeri Anda ke ImageView)
    implementation("io.coil-kt:coil:2.6.0")
    implementation(libs.androidx.fragment.ktx)
}