import java.util.Properties

plugins {
    alias(libs.plugins.android.application)
    alias(libs.plugins.kotlin.compose)
    kotlin("plugin.serialization") version "2.3.0"
    id("com.google.gms.google-services")
}

val localProperties = Properties()
val localPropertiesFile: File = rootProject.file("local.properties")
if (localPropertiesFile.exists()) {
    localProperties.load(localPropertiesFile.inputStream())
}

android {
    namespace = "com.example.amtspost"
    compileSdk {
        version = release(36) {
            minorApiLevel = 1
        }
    }

    defaultConfig {
        applicationId = "com.example.amtspost"
        minSdk = 29
        targetSdk = 36
        versionCode = 1
        versionName = "1.0"

        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
        buildConfigField("String", "OPENAI_API_KEY", "\"${localProperties["OPENAI_API_KEY"]}\"")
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
    buildFeatures {
        compose = true
        buildConfig = true
    }
}

dependencies {
    implementation(libs.androidx.core.ktx)
    implementation(libs.androidx.lifecycle.runtime.ktx)
    implementation(libs.androidx.activity.compose)
    implementation(platform(libs.androidx.compose.bom))
    implementation(libs.androidx.compose.ui)
    implementation(libs.androidx.compose.ui.graphics)
    implementation(libs.androidx.compose.ui.tooling.preview)
    implementation(libs.androidx.compose.material3)

    //noinspection UseTomlInstead
    implementation("org.jetbrains.kotlinx:kotlinx-serialization-json:1.11.0")
    implementation(libs.androidx.navigation.compose)
    implementation(libs.androidx.compose.runtime)

    //noinspection UseTomlInstead
    implementation(platform("com.google.firebase:firebase-bom:34.13.0"))
    //noinspection UseTomlInstead
    implementation("com.google.firebase:firebase-firestore")
    implementation(libs.androidx.navigation.compose)
    //noinspection UseTomlInstead
    implementation("org.jetbrains.kotlinx:kotlinx-serialization-json:1.11.0")

    //noinspection UseTomlInstead
    implementation(platform("io.ktor:ktor-bom:3.5.0"))
    //noinspection UseTomlInstead
    implementation("io.ktor:ktor-client-android")
    //noinspection UseTomlInstead
    implementation("io.ktor:ktor-client-content-negotiation")
    //noinspection UseTomlInstead
    implementation("io.ktor:ktor-serialization-kotlinx-json")

    //noinspection UseTomlInstead
    implementation(platform("org.jetbrains.exposed:exposed-bom:1.3.0"))
    //noinspection UseTomlInstead
    implementation("org.jetbrains.exposed:exposed-core")
    //noinspection UseTomlInstead
    implementation("org.jetbrains.exposed:exposed-jdbc")
    //noinspection UseTomlInstead
    implementation("org.jetbrains.exposed:exposed-dao")
    //noinspection UseTomlInstead
    implementation("org.jetbrains.exposed:exposed-kotlin-datetime")

    //noinspection UseTomlInstead
    implementation("com.h2database:h2:2.4.240")

    //noinspection UseTomlInstead
    implementation("androidx.compose.material:material-icons-extended")

    testImplementation(libs.junit)
    androidTestImplementation(libs.androidx.junit)
    androidTestImplementation(libs.androidx.espresso.core)
    androidTestImplementation(platform(libs.androidx.compose.bom))
    androidTestImplementation(libs.androidx.compose.ui.test.junit4)
    debugImplementation(libs.androidx.compose.ui.tooling)
    debugImplementation(libs.androidx.compose.ui.test.manifest)
}