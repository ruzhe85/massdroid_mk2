pluginManagement {
    repositories {
        google()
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

rootProject.name = "MassDroidV2"
include(":app")
include(":auto")
include(":automotive")
include(":core")
// 自研 fork 只发手机端：TV 目录保留（跟随上游合并），但不参与构建。
// 想恢复 TV 包，把这一行加回来即可，源码一直是最新的。
// include(":atv")
include(":ui-shared")
