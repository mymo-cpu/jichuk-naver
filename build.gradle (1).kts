plugins {
    id("com.android.application")
    id("org.jetbrains.kotlin.android")
}

android {
    namespace = "com.jichuk.widget"
    compileSdk = 35

    defaultConfig {
        applicationId = "com.jichuk.widget"
        minSdk = 26
        targetSdk = 35
        versionCode = 2
        versionName = "2.0"
    }
    // 서명 정보는 코드에 적지 않고 GitHub Secrets(환경변수)에서 읽습니다.
    // 값이 없으면 기본 debug 서명으로 빌드됩니다.
    val ksFile = System.getenv("KEYSTORE_FILE")
    val hasFixedKey = ksFile != null && file(ksFile).exists()
    signingConfigs {
        if (hasFixedKey) {
            create("fixed") {
                storeFile = file(ksFile!!)
                storePassword = System.getenv("KEYSTORE_PASSWORD")
                keyAlias = System.getenv("KEY_ALIAS") ?: "jichuk"
                keyPassword = System.getenv("KEY_PASSWORD") ?: System.getenv("KEYSTORE_PASSWORD")
            }
        }
    }
    buildTypes {
        if (hasFixedKey) {
            debug { signingConfig = signingConfigs.getByName("fixed") }
        }
        release {
            isMinifyEnabled = false
            if (hasFixedKey) signingConfig = signingConfigs.getByName("fixed")
        }
    }
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }
    kotlinOptions { jvmTarget = "17" }
}
