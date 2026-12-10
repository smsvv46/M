plugins {
    id("com.android.application")
    id("org.jetbrains.kotlin.android")
}

// Where the app loads Stitch from. Pass -PappUrl=https://your-address when building (see the workflow).
val appUrl = (project.findProperty("appUrl") as String?) ?: "https://example.com"
val verCode = ((project.findProperty("verCode") as String?) ?: "1").toInt()
val verName = (project.findProperty("verName") as String?) ?: "1.0"

android {
    namespace = "app.stitch.messenger"
    compileSdk = 34

    defaultConfig {
        applicationId = "app.stitch.messenger"
        minSdk = 24
        targetSdk = 34
        versionCode = verCode
        versionName = verName
        buildConfigField("String", "APP_URL", "\"$appUrl\"")
    }

    signingConfigs {
        create("stitch") {
            storeFile = file("../stitch.jks")
            storePassword = "stitchpass123"
            keyAlias = "stitch"
            keyPassword = "stitchpass123"
        }
    }

    buildTypes {
        release {
            isMinifyEnabled = false
            signingConfig = signingConfigs.getByName("stitch")
        }
    }

    buildFeatures { buildConfig = true }
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }
    kotlinOptions { jvmTarget = "17" }
}

dependencies {
    implementation("androidx.core:core-ktx:1.13.1")
    implementation("androidx.appcompat:appcompat:1.7.0")
}
