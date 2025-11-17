import org.jetbrains.kotlin.gradle.dsl.KotlinAndroidProjectExtension
import kotlin.apply
import kotlin.jvm.java

plugins {
    alias(libs.plugins.android.application)
 //   alias(libs.plugins.kotlin.android)
}

android {
    namespace = "com.example.myapplication"
    compileSdk = 36

    defaultConfig {
        applicationId = "com.example.myapplication"
        minSdk = 24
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
        sourceCompatibility = JavaVersion.VERSION_23
        targetCompatibility = JavaVersion.VERSION_23
    }

    buildFeatures {
        viewBinding = true
    }
}

dependencies {
    implementation(project(":mylibrary"))
    implementation(project(":mylibrary2"))
    implementation(project(":mylibrary3"))
    implementation(project(":mylibrary4"))
    implementation(libs.androidx.core.ktx)
    implementation(libs.androidx.appcompat)
    implementation(libs.material)
    implementation(libs.androidx.constraintlayout)
    implementation(libs.androidx.navigation.fragment.ktx)
    implementation(libs.androidx.navigation.ui.ktx)
    testImplementation(libs.junit)
    androidTestImplementation(libs.androidx.junit)
    androidTestImplementation(libs.androidx.espresso.core)
}

extensions.getByType(KotlinAndroidProjectExtension::class.java).apply {
        jvmToolchain(23)
}
extensions.getByType(org.gradle.api.plugins.JavaPluginExtension::class.java).apply {
    toolchain.languageVersion.set(org.gradle.jvm.toolchain.JavaLanguageVersion.of(23))
}
