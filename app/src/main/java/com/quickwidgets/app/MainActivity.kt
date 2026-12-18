package com.quickwidgets.app

import android.Manifest
import android.app.Activity
import android.content.pm.PackageManager
import android.graphics.Typeface
import android.os.Build
import android.os.Bundle
import android.provider.Settings
import android.text.InputType
import android.view.ViewGroup
import android.widget.Button
import android.widget.EditText
import android.widget.LinearLayout
import android.widget.ScrollView
import android.widget.TextView
import android.widget.Toast

class MainActivity : Activity() {

    private lateinit var status: TextView

    private fun canWrite() =
        checkSelfPermission(Manifest.permission.WRITE_SECURE_SETTINGS) == PackageManager.PERMISSION_GRANTED

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val pad = (16 * resources.displayMetrics.density).toInt()

        val root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(pad, pad * 3, pad, pad)
        }

        fun label(s: String, size: Float = 16f) = TextView(this).apply {
            text = s
            textSize = size
            setPadding(0, pad / 2, 0, pad / 2)
        }

        root.addView(label("Quick Widgets", 28f))
        status = label("")
        root.addView(status)

        root.addView(label("Private DNS hostname"))
        val host = EditText(this).apply {
            setText(Prefs.hostname(this@MainActivity))
            setSingleLine()
            inputType = InputType.TYPE_CLASS_TEXT or InputType.TYPE_TEXT_VARIATION_URI
        }
        root.addView(host)

        root.addView(Button(this).apply {
            text = "Save hostname"
            setOnClickListener {
                val h = host.text.toString().trim()
                if (h.isEmpty()) return@setOnClickListener
                Prefs.setHostname(this@MainActivity, h)
                // If Private DNS is currently on, apply the new hostname straight away
                if (canWrite() && Settings.Global.getString(contentResolver, "private_dns_mode") == "hostname") {
                    Settings.Global.putString(contentResolver, "private_dns_specifier", h)
                }
                Toast.makeText(this@MainActivity, "Saved", Toast.LENGTH_SHORT).show()
            }
        })

        root.addView(label("One-time setup", 20f))
        root.addView(label("Connect the phone to a PC with USB debugging on and run:", 14f))
        root.addView(label("adb shell pm grant $packageName android.permission.WRITE_SECURE_SETTINGS", 14f).apply {
            setTextIsSelectable(true)
            typeface = Typeface.MONOSPACE
        })

        root.addView(label("Adding the tiles", 20f))
        root.addView(label(
            "Swipe down twice, tap the edit (pencil) icon, and drag \"Private DNS\" and " +
                "\"Proton VPN\" into your active tiles. Long-press a tile to open this screen.", 14f
        ))

        setContentView(ScrollView(this).apply {
            addView(root, ViewGroup.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT))
        })
    }

    override fun onResume() {
        super.onResume()
        val perm = if (canWrite()) "Permission: granted" else "Permission: NOT granted yet (see setup below)"
        status.text = if (Build.VERSION.SDK_INT < Build.VERSION_CODES.P) {
            "$perm\nNote: Private DNS needs Android 9+, so that tile is unavailable on this device."
        } else perm
    }
}
