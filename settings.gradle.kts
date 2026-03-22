import java.util.Properties

pluginManagement {
    repositories {
        maven {
            url = uri("http://mirrors.cloud.tencent.com/nexus/repository/maven-public/")
            // 允许使用 HTTP 协议 (默认 Gradle 7+ 强制 HTTPS)
            isAllowInsecureProtocol = true
        }
        google {
            content {
                includeGroupByRegex("com\\.android.*")
                includeGroupByRegex("com\\.google.*")
                includeGroupByRegex("androidx.*")
            }
        }
        mavenCentral()
        gradlePluginPortal()
    }
}
plugins {
    id("org.gradle.toolchains.foojay-resolver-convention") version "1.0.0"
}

val myreposdkGradleProps = Properties().apply {
    val f = rootDir.resolve("gradle.properties")
    if (f.isFile) f.reader().use { load(it) }
}

dependencyResolutionManagement {
    repositoriesMode.set(RepositoriesMode.FAIL_ON_PROJECT_REPOS)
    repositories {
        maven {
            url = uri("http://mirrors.cloud.tencent.com/nexus/repository/maven-public/")
            // 允许使用 HTTP 协议 (默认 Gradle 7+ 强制 HTTPS)
            isAllowInsecureProtocol = true
        }
        google()
        mavenCentral()
        // 与源码同库的 Maven 产物（执行 :myreposdk-lib:publish 后提交 maven-repo/ 即可随代码上库）
        maven {
            url = uri(rootDir.resolve("maven-repo"))
            content {
                includeGroupByRegex("com\\.myupport\\.myreposdk.*")
            }
        }
        myreposdkGradleProps.getProperty("myreposdk.maven.raw.base.url")?.trim()?.takeIf { it.isNotEmpty() }?.let { rawBase ->
            maven {
                url = uri(rawBase)
                content {
                    includeGroupByRegex("com\\.myupport\\.myreposdk.*")
                }
            }
        }
    }
}

rootProject.name = "myreposdk"
include(":app")
include(":myreposdk-lib")
 