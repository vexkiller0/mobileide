package com.mobileide.generator

import java.io.File

object SourceGenerator {

    fun createClass(
        pkg:String,
        cls:String,
        path:String
    ) {

        File("$path/$cls.kt").writeText(
            "package $pkg\n\nclass $cls"
        )
    }
}
