import java.util.Properties

plugins {
    id("com.android.application")
}

// La clave de release nunca se versiona. Ver signing.properties (ignorado por Git).
val signingProps = Properties().apply {
    val f = rootProject.file("signing.properties")
    if (f.exists()) f.inputStream().use { load(it) }
}
val releaseStore = file(
    signingProps.getProperty(
        "storeFile",
        "${System.getProperty("user.home")}/.artex/artex-release.jks",
    ),
)
val releasePass = signingProps.getProperty("storePassword", "")
val releaseAlias = signingProps.getProperty("keyAlias", "artex")
val hasReleaseKey = releaseStore.exists() && releasePass.isNotBlank()

android {
    namespace = "com.honer.artexmobile"
    compileSdk = 36
    buildToolsVersion = "36.0.0"

    defaultConfig {
        applicationId = "com.honer.artexmobile"
        minSdk = 24
        targetSdk = 34
        versionCode = 3
        versionName = "1.1.0-rebuild"
        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
    }

    signingConfigs {
        create("release") {
            if (hasReleaseKey) {
                storeFile = releaseStore
                storePassword = releasePass
                keyAlias = releaseAlias
                keyPassword = signingProps.getProperty("keyPassword", releasePass)
            }
        }
    }

    buildTypes {
        debug {
            isDebuggable = true
        }
        release {
            isDebuggable = false
            isMinifyEnabled = true
            isShrinkResources = true
            signingConfig = if (hasReleaseKey) {
                signingConfigs.getByName("release")
            } else {
                null
            }
            proguardFiles(
                getDefaultProguardFile("proguard-android-optimize.txt"),
                "proguard-rules.pro",
            )
        }
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }

    packaging {
        resources.excludes += setOf("META-INF/*.kotlin_module", "DebugProbesKt.bin")
    }

    lint {
        abortOnError = true
        checkReleaseBuilds = false
    }
}

dependencies {
    implementation("androidx.appcompat:appcompat:1.7.0")
    implementation("org.jetbrains.kotlin:kotlin-stdlib:2.0.21")
    implementation("org.jetbrains.kotlinx:kotlinx-coroutines-android:1.9.0")

    androidTestImplementation("androidx.test:core:1.6.1")
    androidTestImplementation("androidx.test:runner:1.6.2")
    androidTestImplementation("androidx.test.ext:junit:1.2.1")

    testImplementation("junit:junit:4.13.2")
}
