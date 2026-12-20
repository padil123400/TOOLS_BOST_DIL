package com.toolsbostdil

import android.app.Activity
import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.provider.Settings
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TextView

class MainActivity : Activity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val layout = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(32, 48, 32, 32)
            setBackgroundColor(0xFF101014.toInt())
        }
        val title = TextView(this).apply {
            text = "TOOLS BOST DIL"
            textSize = 26f
            setTextColor(0xFFFF4545.toInt())
        }
        val info = TextView(this).apply {
            text = "Floating companion • Android 11–16\nPanel berisi simulator latihan dan monitor perangkat."
            textSize = 15f
            setTextColor(0xFFFFFFFF.toInt())
            setPadding(0, 20, 0, 20)
        }
        val permission = Button(this).apply {
            text = "Aktifkan Display over other apps"
            setOnClickListener {
                startActivity(Intent(Settings.ACTION_MANAGE_OVERLAY_PERMISSION,
                    Uri.parse("package:$packageName")))
            }
        }
        val start = Button(this).apply {
            text = "Tampilkan Floating Bubble"
            setOnClickListener {
                if (Settings.canDrawOverlays(this@MainActivity)) {
                    startService(Intent(this@MainActivity, FloatingService::class.java))
                } else {
                    permission.performClick()
                }
            }
        }
        layout.addView(title); layout.addView(info); layout.addView(permission); layout.addView(start)
        setContentView(layout)
    }
}
