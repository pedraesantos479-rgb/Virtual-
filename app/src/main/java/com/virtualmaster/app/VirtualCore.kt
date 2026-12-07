package com.virtualmaster.app

import android.content.Context

object VirtualCore {
    private val added = linkedSetOf<String>()

    fun add(pkg: String) { added.add(pkg) }
    fun remove(pkg: String) { added.remove(pkg) }
    fun list(): List<String> = added.toList()

    fun launch(ctx: Context, pkg: String): Boolean {
        val intent = ctx.packageManager.getLaunchIntentForPackage(pkg) ?: return false
        ctx.startActivity(intent)
        return true
    }
}
