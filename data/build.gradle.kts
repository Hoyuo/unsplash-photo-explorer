import java.util.Properties

plugins {
    alias(libs.plugins.android.library)
    alias(libs.plugins.ktlint)
}

val unsplashAccessKey: String =
    Properties()
        .apply {
            val f = rootProject.file("local.properties")
            if (f.exists()) f.inputStream().use { load(it) }
        }.getProperty("UNSPLASH_ACCESS_KEY")
        ?: System.getenv("UNSPLASH_ACCESS_KEY")
        ?: ""

android {
    namespace = "me.hoyuo.unsplashphotoexplorer.data"
    compileSdk = 37

    defaultConfig {
        minSdk = 26
    }
    buildFeatures {
        buildConfig = true
    }
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }
    testOptions {
        unitTests {
            isReturnDefaultValues = true
        }
    }
}

kotlin {
    jvmToolchain(17)
}

dependencies {
    implementation(project(":domain"))
}
