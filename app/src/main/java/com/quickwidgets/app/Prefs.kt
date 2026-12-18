package com.quickwidgets.app

import android.content.Context

object Prefs {
    private fun sp(c: Context) = c.getSharedPreferences("quickwidgets", Context.MODE_PRIVATE)

    fun hostname(c: Context): String =
        sp(c).getString("dns_host", "dns.adguard-dns.com") ?: "dns.adguard-dns.com"

    fun setHostname(c: Context, v: String) = sp(c).edit().putString("dns_host", v).apply()

    /** The DNS mode to go back to when the tile is switched off. */
    fun previousMode(c: Context): String =
        sp(c).getString("dns_prev_mode", "opportunistic") ?: "opportunistic"

    fun setPreviousMode(c: Context, v: String) = sp(c).edit().putString("dns_prev_mode", v).apply()
}
