import org.jetbrains.kotlin.gradle.dsl.KotlinAndroidProjectExtension
import kotlin.apply
import kotlin.jvm.java

plugins {
    alias(libs.plugins.android.library)
  //  alias(libs.plugins.kotlin.android)
}

android {
    namespace = "com.example.mylibrary4"
    compileSdk = 36

    defaultConfig {
        minSdk = 24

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
        sourceCompatibility = JavaVersion.VERSION_23
        targetCompatibility = JavaVersion.VERSION_23
    }

}

dependencies {

    implementation(libs.androidx.core.ktx)
    implementation(libs.androidx.appcompat)
    implementation(libs.material)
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

