package com.srtvbox.launcher

import android.app.Activity
import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.view.Gravity
import android.view.View
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TextView
import android.widget.Toast

class MainActivity : Activity() {
    private val bg = 0xFF101827.toInt()
    private val card = 0xFF263244.toInt()
    private val white = 0xFFFFFFFF.toInt()
    private val blue = 0xFF38BDF8.toInt()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        window.decorView.systemUiVisibility =
            View.SYSTEM_UI_FLAG_FULLSCREEN or View.SYSTEM_UI_FLAG_HIDE_NAVIGATION or
            View.SYSTEM_UI_FLAG_IMMERSIVE_STICKY

        val root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            gravity = Gravity.CENTER
            setPadding(36, 22, 36, 22)
            setBackgroundColor(bg)
        }

        val title = TextView(this).apply {
            text = "SR TV BOX"
            textSize = 34f
            setTextColor(white)
            gravity = Gravity.CENTER
        }
        root.addView(title)

        val phone = TextView(this).apply {
            text = "01743741910"
            textSize = 17f
            setTextColor(blue)
            gravity = Gravity.CENTER
            setPadding(0, 4, 0, 24)
        }
        root.addView(phone)

        val row1 = makeRow()
        row1.addView(makeButton("▶  YouTube") { openApp("com.google.android.youtube.tv", "https://www.youtube.com") })
        row1.addView(makeButton("◉  Fast.com") { openUrl("https://fast.com") })
        row1.addView(makeButton("🌐  Browser") { openUrl("https://www.google.com") })
        root.addView(row1)

        val row2 = makeRow()
        row2.addView(makeButton("WhatsApp") { openApp("com.whatsapp", "https://www.whatsapp.com") })
        row2.addView(makeButton("Settings") {
            try { startActivity(Intent(android.provider.Settings.ACTION_SETTINGS)) }
            catch (_: Exception) { Toast.makeText(this, "Settings চালু করা যাচ্ছে না", Toast.LENGTH_SHORT).show() }
        })
        row2.addView(makeButton("All Apps") {
            try { startActivity(Intent(android.provider.Settings.ACTION_MANAGE_APPLICATIONS_SETTINGS)) }
            catch (_: Exception) { Toast.makeText(this, "Apps তালিকা খোলা যাচ্ছে না", Toast.LENGTH_SHORT).show() }
        })
        root.addView(row2)

        val footer = TextView(this).apply {
            text = "Your Smart Entertainment"
            textSize = 13f
            setTextColor(0xFF9CA3AF.toInt())
            gravity = Gravity.CENTER
            setPadding(0, 24, 0, 0)
        }
        root.addView(footer)
        setContentView(root)
        row1.getChildAt(0).requestFocus()
    }

    private fun makeRow(): LinearLayout = LinearLayout(this).apply {
        orientation = LinearLayout.HORIZONTAL
        gravity = Gravity.CENTER
        setPadding(0, 8, 0, 8)
    }

    private fun makeButton(label: String, action: () -> Unit): Button =
        Button(this).apply {
            text = label
            textSize = 17f
            isAllCaps = false
            setTextColor(white)
            setBackgroundTintList(android.content.res.ColorStateList.valueOf(card))
            setPadding(18, 18, 18, 18)
            isFocusable = true
            isFocusableInTouchMode = true
            val lp = LinearLayout.LayoutParams(0, 100, 1f).apply {
                setMargins(9, 0, 9, 0)
            }
            layoutParams = lp
            setOnClickListener { action() }
            setOnFocusChangeListener { v, hasFocus ->
                v.scaleX = if (hasFocus) 1.06f else 1.0f
                v.scaleY = if (hasFocus) 1.06f else 1.0f
                v.backgroundTintList = android.content.res.ColorStateList.valueOf(
                    if (hasFocus) 0xFF0B6B96.toInt() else card
                )
            }
        }

    private fun openUrl(url: String) {
        try {
            startActivity(Intent(Intent.ACTION_VIEW, Uri.parse(url)))
        } catch (_: Exception) {
            Toast.makeText(this, "কোনো Browser পাওয়া যায়নি", Toast.LENGTH_SHORT).show()
        }
    }

    private fun openApp(packageName: String, fallbackUrl: String) {
        val launch = packageManager.getLaunchIntentForPackage(packageName)
        if (launch != null) startActivity(launch) else openUrl(fallbackUrl)
    }
}
