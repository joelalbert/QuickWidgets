package com.quickwidgets.app

import android.content.Context
import android.net.ConnectivityManager
import android.net.NetworkCapabilities
import android.service.quicksettings.Tile
import android.widget.Toast

/**
 * Android does not let one app switch another app's VPN on, so this tile
 * shows whether a VPN is up and opens Proton VPN when tapped.
 */
class ProtonVpnTile : BaseTile() {

    private val protonPackage = "com.protonvpn.android"

    private fun vpnActive(): Boolean {
        val cm = getSystemService(Context.CONNECTIVITY_SERVICE) as ConnectivityManager
        val caps = cm.getNetworkCapabilities(cm.activeNetwork) ?: return false
        return caps.hasTransport(NetworkCapabilities.TRANSPORT_VPN)
    }

    override fun computeState(): Int = if (vpnActive()) Tile.STATE_ACTIVE else Tile.STATE_INACTIVE

    override fun computeSubtitle(): String = if (vpnActive()) "Connected" else "Tap to open"

    override fun handleTap() {
        val launch = packageManager.getLaunchIntentForPackage(protonPackage)
        if (launch == null) {
            Toast.makeText(this, "Proton VPN is not installed", Toast.LENGTH_LONG).show()
        } else {
            openActivity(launch)
        }
    }
}
