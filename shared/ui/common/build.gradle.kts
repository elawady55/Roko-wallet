plugins {
    id("ivy.feature")
}

android {
    namespace = "com.ivy.common"
}

dependencies {
    implementation(projects.shared.base)
    implementation(projects.shared.data.core)
    implementation(projects.shared.domain)
    implementation(projects.shared.ui.core)
    implementation(projects.shared.ui.navigation)

    implementation(libs.keval)
    implementation(libs.datastore)

    testImplementation(projects.shared.ui.testing)
}
