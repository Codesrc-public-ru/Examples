// ❌ Старый API (Устаревший подход):
android.applicationVariants.all { variant ->
    tasks.create("print${variant.name}") {
        doLast { println(variant.name) }
    }
}

// ✅ androidComponents (Современный подход):
androidComponents.onVariants { variant ->
    tasks.register("print${variant.name.capitalize()}") {
        doLast {
            println(variant.name)
        }
    }
}

androidComponents.beforeVariants { variantBuilder ->
    if (variantBuilder.buildType == "release") {
        variantBuilder.enable = false
    }
}