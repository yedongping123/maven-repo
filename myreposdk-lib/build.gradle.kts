plugins {
    alias(libs.plugins.android.library)
    `maven-publish`
}

val libMavenGroup: String = findProperty("myreposdk.maven.group") as String? ?: "com.myupport.myreposdk"
val libMavenArtifactId: String = findProperty("myreposdk.maven.artifactId") as String? ?: "myreposdk-lib"
val libMavenVersion: String = findProperty("myreposdk.maven.version") as String? ?: "1.0.0"

val mavenPublishDir =
    (findProperty("myreposdk.maven.publish.dir") as String?)
        ?.trim()
        ?.takeIf { it.isNotEmpty() }
        ?.let { rootProject.file(it) }
        ?: rootProject.file("maven-repo")

group = libMavenGroup
version = libMavenVersion

android {
    namespace = "com.myupport.myreposdk.lib"
    compileSdk {
        version = release(36) {
            minorApiLevel = 1
        }
    }

    defaultConfig {
        minSdk = 34
        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
        consumerProguardFiles("consumer-rules.pro")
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

    publishing {
        singleVariant("release") {
            withSourcesJar()
        }
    }
}

dependencies {}

afterEvaluate {
    publishing {
        publications {
            register<MavenPublication>("release") {
                groupId = libMavenGroup
                artifactId = libMavenArtifactId
                version = libMavenVersion
                from(components["release"])
                pom {
                    name.set(libMavenArtifactId)
                    description.set("myreposdk Android library")
                }
            }
        }
        repositories {
            maven {
                name = "GitHubMavenRepo"
                url = uri(mavenPublishDir)
            }
        }
    }
}
