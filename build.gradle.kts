//import com.diffplug.gradle.spotless.FormatExtension
//import com.diffplug.spotless.LineEnding

plugins {
    `java-gradle-plugin`
    `kotlin-dsl`
    `maven-publish`
    id("groovy-gradle-plugin")
    id("com.github.ben-manes.versions") version "0.51.0"
}

val projectVersion: String by extra
val projectGroup: String by extra
val projectName: String by extra

base {
    group = projectGroup
    archivesName.set(projectName)
    version = projectVersion
}
java.toolchain.languageVersion.set(JavaLanguageVersion.of(17))

// Duplicated in settings.gradle.kts
repositories {
    mavenCentral()
    gradlePluginPortal()
    maven("https://maven.fabricmc.net/") {
        content {
            includeGroup("net.fabricmc")
        }
    }
    maven("https://maven.parchmentmc.org/") {
        content {
            includeGroup("org.parchmentmc")
            includeGroup("org.parchmentmc.feather")
            includeGroup("org.parchmentmc.data")
        }
    }
    maven("https://maven.minecraftforge.net/releases") {
        content {
            includeGroup("net.minecraftforge")
            includeGroup("net.minecraftforge.gradle")
        }
    }
    maven("https://repo.spongepowered.org/repository/maven-public") {
        content {
            includeGroup("org.spongepowered")
        }
    }
}

dependencies {
    implementation(libs.plugin.kotlin)
    implementation(libs.plugin.spotless)
    implementation(libs.plugin.vanillaGradle)
    implementation(libs.plugin.loom)
    implementation(libs.plugin.curseForgeGradle)
    implementation(libs.plugin.minotaur)
    implementation(libs.plugin.changelog)
    implementation(libs.plugin.forgeGradle)
    implementation(libs.plugin.librarian)
    implementation(libs.plugin.mixinGradle)
    implementation(libs.plugin.taskTree)
    implementation(libs.plugin.github)
}

//spotless {
//    encoding = StandardCharsets.UTF_8
//    lineEndings = LineEnding.UNIX
//
//    fun FormatExtension.defaults() {
//        endWithNewline()
//        trimTrailingWhitespace()
//        indentWithSpaces(4)
//    }
//
//    java {
//        defaults()
//        removeUnusedImports()
//    }
//
//    val ktlintConfig = mapOf(
//        "ktlint_standard_no-wildcard-imports" to "disabled",
//    )
//
//    kotlinGradle {
//        defaults()
//        ktlint().editorConfigOverride(ktlintConfig)
//    }
//
//    kotlin {
//        defaults()
//        ktlint().editorConfigOverride(ktlintConfig)
//    }
//}

gradlePlugin {
    website.set("https://github.com/SirEdvin")
    vcsUrl.set("https://github.com/SirEdvin/Peripheralium")
    group = projectGroup
    version = projectVersion

}

tasks.publish {
    dependsOn("check")
}

publishing {
    repositories {
        maven("https://maven.vanutp.dev/main") {
            name = "vanutp"
            credentials {
                username = System.getenv("REGISTRY_USERNAME")
                password = System.getenv("REGISTRY_TOKEN")
            }
        }
    }
}
