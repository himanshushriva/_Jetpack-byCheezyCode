pluginManagement {
    repositories {
        google {
            content {
                includeGroupByRegex("com\\.android.*")
                includeGroupByRegex("com\\.google.*")
                includeGroupByRegex("androidx.*")
            }
        }
        mavenCentral()
        gradlePluginPortal()
    }
}
dependencyResolutionManagement {
    repositoriesMode.set(RepositoriesMode.FAIL_ON_PROJECT_REPOS)
    repositories {
        google()
        mavenCentral()
    }
}

// Order of projects created in JetpackByCheezyCode
rootProject.name = "JetpackByCheezyCode"
include(":app")
include(":viewmodel")
include(":lifecycleobservers")
include(":quotesapp")
include(":livedata")
include(":databinding")
include(":roomdatabase")
include(":mvvm_demo")
include(":diffutilwithlistadapter")
include(":retrofitexample")
include(":randomquote")
