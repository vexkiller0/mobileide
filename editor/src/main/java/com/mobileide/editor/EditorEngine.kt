package com.mobileide.editor

interface EditorEngine {

    fun open(path:String)
    fun save()
    fun close()
}
