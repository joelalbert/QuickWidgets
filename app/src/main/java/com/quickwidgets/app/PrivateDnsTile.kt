package com.quickwidgets.app

import android.Manifest
import android.content.Intent
import android.content.pm.PackageManager
import android.os.Build
import android.provider.Settings
import android.service.quicksettings.Tile
import android.widget.Toast

class PrivateDnsTile : BaseTile() {

    /** Private DNS was introduced in Android 9 (API 28). */
    private fun supported() = Build.VERSION.SDK_INT >= Build.VERSION_CODES.P

    private fun canWrite() =
        checkSelfPermission(Manifest.permission.WRITE_SECURE_SETTINGS) == PackageManager.PERMISSION_GRANTED

    private fun mode(): String? = Settings.Global.getString(contentResolver, "private_dns_mode")

    private fun isOn() = mode() == "hostname"

    override fun computeState(): Int = when {
        !supported() -> Tile.STATE_UNAVAILABLE
        canWrite() && isOn() -> Tile.STATE_ACTIVE
        else -> Tile.STATE_INACTIVE
    }

    override fun computeSubtitle(): String = when {
        !supported() -> "Needs Android 9+"
        !canWrite() -> "Setup needed"
        isOn() -> Settings.Global.getString(contentResolver, "private_dns_specifier") ?: "On"
        else -> "Off"
    }

    override fun handleTap() {
        if (!supported()) {
            Toast.makeText(this, "Private DNS needs Android 9 or newer", Toast.LENGTH_LONG).show()
            return
        }
        if (!canWrite()) {
            openActivity(Intent(this, MainActivity::class.java))
            return
        }
        try {
            if (isOn()) {
                // Restore whatever mode was active before (Automatic by default)
                Settings.Global.putString(contentResolver, "private_dns_mode", Prefs.previousMode(this))
            } else {
                Prefs.setPreviousMode(this, mode() ?: "opportunistic")
                Settings.Global.putString(contentResolver, "private_dns_specifier", Prefs.hostname(this))
                Settings.Global.putString(contentResolver, "private_dns_mode", "hostname")
            }
        } catch (e: SecurityException) {
            Toast.makeText(this, "Permission missing, open Quick Widgets", Toast.LENGTH_LONG).show()
        }
    }
}
