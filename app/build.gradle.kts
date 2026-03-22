plugins {
    alias(libs.plugins.android.application)
}

android {
    namespace = "com.myupport.myreposdk"
    compileSdk {
        version = release(36) {
            minorApiLevel = 1
        }
    }

    defaultConfig {
        applicationId = "com.myupport.myreposdk"
        minSdk = 34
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
}

val useLocalLib = findProperty("myreposdk.useLocalLib")?.toString() != "false"
val myreposdkGroup: String = findProperty("myreposdk.maven.group") as String? ?: "com.myupport.myreposdk"
val myreposdkArtifact: String = findProperty("myreposdk.maven.artifactId") as String? ?: "myreposdk-lib"
val myreposdkVersion: String = findProperty("myreposdk.maven.version") as String? ?: "1.0.0"

dependencies {
    if (useLocalLib) {
        implementation(project(":myreposdk-lib"))
    } else {
        implementation("${myreposdkGroup}:${myreposdkArtifact}:${myreposdkVersion}")
    }
    implementation(libs.appcompat)
    implementation(libs.material)
    implementation(libs.activity)
    implementation(libs.constraintlayout)
    testImplementation(libs.junit)
    androidTestImplementation(libs.ext.junit)
    androidTestImplementation(libs.espresso.core)
}