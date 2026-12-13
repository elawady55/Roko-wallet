plugins {
    id("ivy.feature")
}

android {
    namespace = "com.ivy.transactioneditor"
}

dependencies {
    implementation(projects.shared.base)
    implementation(projects.shared.data.core)
    implementation(projects.shared.domain)
    implementation(projects.shared.ui.core)
    implementation(projects.shared.ui.navigation)
    implementation(projects.feature.common)
    // Still needs legacy-code for money formatting/amount input, IvyCurrency and the period model
    // (TimePeriod, PeriodState, ...). Removing that is task 008; then move this module to shared/ui.
    implementation(projects.temp.legacyCode)
}
