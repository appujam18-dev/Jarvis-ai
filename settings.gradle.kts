pluginManagement {
    repositories {
        google()
        mavenCentral()
        gradlePluginPortal()
    }
}
dependencyResolutionManagement {
    repositoriesMode.set(RepositoriesMode.FAIL_ON_PROJECT_REPOS)
    git status --short
    cat > app/build.gradle.kts <<'EOF'
    plugins {
            id("com.android.application")
                id("org.jetbrains.kotlin.android")
    }

    android {
            namespace = "com.jarvis.assistant"
                compileSdk = 35

                    defaultConfig {
                                applicationId = "com.jarvis.assistant"
                                        minSdk = 26
                                                targetSdk = 35
                                                        versionCode = 1
                                                                versionName = "1.0"
                    }
    }
    EOF

    echo "App Gradle file created!"
    
                    }
    }
    }