package com.quickwidgets.app

import android.app.PendingIntent
import android.content.Intent
import android.os.Build
import android.service.quicksettings.TileService

/**
 * Base class for every tile. To add a new Quick Widget:
 *  1. Subclass BaseTile and implement computeState() and handleTap().
 *  2. Add a <service> entry for it in AndroidManifest.xml.
 */
abstract class BaseTile : TileService() {

    /** One of Tile.STATE_ACTIVE / STATE_INACTIVE / STATE_UNAVAILABLE */
    abstract fun computeState(): Int

    /** Small text under the tile label (shown on Android 10+ only). */
    open fun computeSubtitle(): String? = null

    /** Called when the user taps the tile. */
    abstract fun handleTap()

    override fun onStartListening() {
        refresh()
    }

    override fun onClick() {
        handleTap()
        refresh()
    }

    protected fun refresh() {
        val tile = qsTile ?: return
        tile.state = computeState()
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.Q) {
            tile.subtitle = computeSubtitle()
        }
        tile.updateTile()
    }

    /** Launches an activity and collapses the shade. */
    protected fun openActivity(intent: Intent) {
        intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
        if (Build.VERSION.SDK_INT >= 34) {
            val pi = PendingIntent.getActivity(this, 0, intent, PendingIntent.FLAG_IMMUTABLE)
            startActivityAndCollapse(pi)
        } else {
            @Suppress("DEPRECATION")
            startActivityAndCollapse(intent)
        }
    }
}
