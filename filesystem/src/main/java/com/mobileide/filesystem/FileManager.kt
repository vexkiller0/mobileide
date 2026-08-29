package com.mobileide.filesystem

import java.io.File

object FileManager {

    fun create(path:String) {
        File(path).createNewFile()
    }

    fun delete(path:String) {
        File(path).delete()
    }
}
