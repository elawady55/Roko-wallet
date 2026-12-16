plugins {
    id("ivy.module")
    org.jetbrains.kotlin.plugin.compose
}

extensions.configure<com.android.build.api.dsl.LibraryExtension> {
    // Compose
    buildFeatures {
        compose = true
    }
}

dependencies {
    implementation(libs.bundles.glance)
    implementation(libs.bundles.activity)
}
