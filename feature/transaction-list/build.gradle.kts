plugins {
    id("ivy.feature")
}

android {
    namespace = "com.ivy.transactionlist"
}

dependencies {
    implementation(projects.shared.base)
    implementation(projects.shared.data.core)
    implementation(projects.shared.domain)
    implementation(projects.shared.ui.core)
    implementation(projects.shared.ui.navigation)
    // For the legacy Transaction/Account models (task 006); move to shared/ui once they are gone.
    implementation(projects.temp.legacyCode)
}
