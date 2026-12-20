package com.toolsbostdil

import android.app.Service
import android.content.Intent
import android.graphics.PixelFormat
import android.os.IBinder
import android.view.Gravity
import android.view.WindowManager
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TextView

class FloatingService : Service() {
    private lateinit var wm: WindowManager
    private var bubble: Button? = null
    private var panel: LinearLayout? = null

    override fun onCreate() {
        super.onCreate()
        wm = getSystemService(WINDOW_SERVICE) as WindowManager
        val b = Button(this).apply {
            text = "DIL"
            setTextColor(0xFFFFFFFF.toInt())
            setBackgroundColor(0xFFB71C1C.toInt())
            setOnClickListener { togglePanel() }
        }
        bubble = b
        wm.addView(b, WindowManager.LayoutParams(
            64, 64, WindowManager.LayoutParams.TYPE_APPLICATION_OVERLAY,
            WindowManager.LayoutParams.FLAG_NOT_FOCUSABLE,
            PixelFormat.TRANSLUCENT
        ).apply { gravity = Gravity.TOP or Gravity.END; x = 20; y = 180 })
    }

    private fun togglePanel() {
        panel?.let { wm.removeView(it); panel = null; return }
        val p = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(22, 18, 22, 18)
            setBackgroundColor(0xEE17171D.toInt())
        }
        val heading = TextView(this).apply {
            text = "TOOLS BOST DIL"
            textSize = 19f
            setTextColor(0xFFFF5252.toInt())
        }
        p.addView(heading)
        listOf(
            "Macro Practice — demo",
            "Sensitivitas — catatan",
            "Pelicin Layar — touch test",
            "Speed Monitor",
            "Aim Training — simulator",
            "ESP Box — visual simulator",
            "Grafik Performa"
        ).forEach { label ->
            p.addView(TextView(this).apply {
                text = label
                textSize = 14f
                setTextColor(0xFFFFFFFF.toInt())
                setPadding(4, 12, 4, 12)
            })
        }
        p.addView(Button(this).apply { text = "Tutup"; setOnClickListener { togglePanel() } })
        panel = p
        wm.addView(p, WindowManager.LayoutParams(
            280, WindowManager.LayoutParams.WRAP_CONTENT,
            WindowManager.LayoutParams.TYPE_APPLICATION_OVERLAY,
            WindowManager.LayoutParams.FLAG_NOT_FOCUSABLE,
            PixelFormat.TRANSLUCENT
        ).apply { gravity = Gravity.TOP or Gravity.END; x = 16; y = 250 })
    }

    override fun onDestroy() {
        bubble?.let { if (it.isAttachedToWindow) wm.removeView(it) }
        panel?.let { if (it.isAttachedToWindow) wm.removeView(it) }
        super.onDestroy()
    }
    override fun onBind(intent: Intent?): IBinder? = null
}
