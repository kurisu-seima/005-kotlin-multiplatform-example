plugins {
    kotlin("multiplatform")
    id("com.android.library")
}

android {
    namespace = "com.example.kotlin_multiplatform_example"
    compileSdk = 34

    defaultConfig {
        minSdk = 24
    }
}

kotlin {
    android()
    iosX64()
    iosArm64()
    iosSimulatorArm64()

    sourceSets {
        val commonMain by getting
        val androidMain by getting

        val iosMain by creating {
            dependsOn(commonMain)
        }
    }
}