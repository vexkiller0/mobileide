plugins {
    kotlin("multiplatform")
}

kotlin {

    androidTarget()

    jvm()

    sourceSets {

        val commonMain by getting

        val androidMain by getting

        val jvmMain by getting
    }
}
