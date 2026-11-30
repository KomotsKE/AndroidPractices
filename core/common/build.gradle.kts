// Общие для всех модулей типы без UI: ошибки загрузки данных и их разбор.
plugins {
    alias(libs.plugins.android.library)
}

android {
    namespace = "com.example.androidpractices.core.common"
    compileSdk {
        version = release(37)
    }

    defaultConfig {
        minSdk = 24
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_11
        targetCompatibility = JavaVersion.VERSION_11
    }
}

dependencies {
    testImplementation(libs.junit)
}
