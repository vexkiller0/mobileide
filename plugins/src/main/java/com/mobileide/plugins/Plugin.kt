package com.mobileide.plugins

interface Plugin {

    fun onLoad()

    fun onEnable()

    fun onDisable()
}
