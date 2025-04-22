import com.android.build.api.dsl.LibraryDefaultConfig

plugins {
    alias(libs.plugins.android.library)
    alias(libs.plugins.dagger.hilt.android)
    alias(libs.plugins.kotlin.android)
    alias(libs.plugins.kotlin.serialization)
    alias(libs.plugins.ksp)
}
android {
    namespace = "mmi.dwdi.client.network"
    compileSdk = libs.versions.compileSdk.get().toInt()
    defaultConfig {
        minSdk = libs.versions.minSdk.get().toInt()

        buildConfigFieldFromGradleProperty("API_BASE_URL", "apiBaseUrl")
        buildConfigFieldFromGradleProperty("API_TOKEN", "apiToken")
    }

    buildFeatures {
        buildConfig = true
    }
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_21
        targetCompatibility = JavaVersion.VERSION_21
    }
    kotlinOptions {
        jvmTarget = JavaVersion.VERSION_21.toString()
    }
}

dependencies {
    implementation(libs.dagger.hilt.android)
    ksp(libs.dagger.hilt.compiler)

    implementation(libs.bundles.retrofit)

    implementation(libs.kotlinx.serialization.json)
    implementation(libs.timber)

    implementation(projects.domain)
}

/*
Takes value from Gradle project property and sets it as Android build config property eg.
 */
fun LibraryDefaultConfig.buildConfigFieldFromGradleProperty(
    androidResourceName: String,
    gradlePropertyName: String,
) {
    val propertyValue = project.properties[gradlePropertyName] as? String
    checkNotNull(propertyValue) { "Gradle property $gradlePropertyName is null" }
    buildConfigField("String", androidResourceName, propertyValue)
}
