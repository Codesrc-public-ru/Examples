gradlePlugin {
    plugins {
        register("androidApp") {
            id = "my.android.application"
            implementationClass = "AndroidApplicationConventionPlugin"
        }
    }
}