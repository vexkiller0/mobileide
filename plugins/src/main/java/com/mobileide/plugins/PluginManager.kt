package com.mobileide.plugins

object PluginManager {

    private val plugins = mutableListOf<Plugin>()

    fun register(plugin:Plugin) {
        plugins += plugin
        plugin.onLoad()
    }
}
