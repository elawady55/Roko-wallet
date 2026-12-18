plugins {
    id("ivy.compose")
    id("app.cash.paparazzi")
}

// The wiki image tests (WikiPreviewTest) run only with -Pwiki; see wiki/scripts/render-images.sh.
val renderWiki = providers.gradleProperty("wiki").isPresent
tasks.withType<Test>().configureEach {
    systemProperty("ivy.wiki", renderWiki)
}

// TODO Remove when https://github.com/google/guava/issues/6567 is fixed.
// See also: https://github.com/google/guava/issues/6801.
dependencies.constraints {
    testImplementation("com.google.guava:guava") {
        attributes {
            attribute(
                TargetJvmEnvironment.TARGET_JVM_ENVIRONMENT_ATTRIBUTE,
                objects.named(TargetJvmEnvironment::class.java, TargetJvmEnvironment.STANDARD_JVM)
            )
        }
        because(
            "Paparazzi's layoutlib and sdk-common depend on Guava's -jre published variant." +
                    "See https://github.com/cashapp/paparazzi/issues/906."
        )
    }
}
