plugins {
    alias(libs.plugins.android.application)
    alias(libs.plugins.kotlin.android)
    id("com.google.devtools.ksp")
}

android {
    namespace = "com.emilioanimalapp"
    compileSdk = 35  // ✅ Simple y correcto

    defaultConfig {
        applicationId = "com.emilioanimalapp"
        minSdk = 26
        targetSdk = 35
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
}

dependencies {
    // ✅ Android básico - Lo que toda app necesita
    implementation(libs.androidx.core.ktx)
    implementation(libs.androidx.appcompat)
    implementation(libs.material)
    implementation(libs.androidx.activity)
    implementation(libs.androidx.constraintlayout)

    // 🗄️ ROOM - Nuestra base de datos
    // EN: Room is like a super organized filing cabinet
    // ES: Room es como un archivero súper organizado
    val roomVersion = "2.6.1"
    implementation("androidx.room:room-runtime:$roomVersion")
    implementation("androidx.room:room-ktx:$roomVersion")
    ksp("androidx.room:room-compiler:$roomVersion")

    // 🧠 VIEWMODEL - El cerebro de nuestra app
    // EN: ViewModel remembers data even when you rotate the screen
    // ES: ViewModel recuerda los datos aunque gires la pantalla
    val lifecycleVersion = "2.8.7"
    implementation("androidx.lifecycle:lifecycle-viewmodel-ktx:$lifecycleVersion")
    implementation("androidx.lifecycle:lifecycle-livedata-ktx:$lifecycleVersion")
    implementation("androidx.activity:activity-ktx:1.9.3")

    // 🖼️ GLIDE - Para mostrar imágenes fácil
    // EN: Glide is like a magic picture frame loader
    // ES: Glide es como un cargador mágico de marcos de fotos
    implementation("com.github.bumptech.glide:glide:4.16.0")

    // 📋 Testing - Para probar que todo funciona
    testImplementation(libs.junit)
    androidTestImplementation(libs.androidx.junit)
    androidTestImplementation(libs.androidx.espresso.core)
}