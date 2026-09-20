// Top-level build file — modern empty skeleton
plugins {
    // версионирование через version catalog, плагины применяются в модулях
    alias(libs.plugins.android.application) apply false
    alias(libs.plugins.kotlin.android) apply false
}

buildscript {
    // fallback для старых инструментов, если нужны
}

tasks.register("clean", Delete::class) {
    delete(rootProject.layout.buildDirectory)
}
