package dev.voindex.client

import android.app.Activity
import android.os.Bundle
import android.graphics.Color
import android.graphics.Typeface
import android.view.Gravity
import android.widget.LinearLayout
import android.widget.TextView
import android.widget.Switch
import android.widget.Toast

class MainActivity : Activity() {

    private val purple = Color.rgb(155, 90, 255)
    private val background = Color.rgb(13, 12, 20)

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(24, 35, 24, 24)
            setBackgroundColor(background)
        }

        val title = TextView(this).apply {
            text = "VOINDEX"
            textSize = 32f
            setTextColor(purple)
            typeface = Typeface.DEFAULT_BOLD
            gravity = Gravity.CENTER
        }
        root.addView(title)

        val subtitle = TextView(this).apply {
            text = "BEDROCK CLIENT  •  ANDROID"
            textSize = 12f
            setTextColor(Color.LTGRAY)
            gravity = Gravity.CENTER
        }
        root.addView(subtitle)

        addSection(root, "PLAYER")
        addSwitch(root, "Sprint")
        addSwitch(root, "Toggle Sneak")

        addSection(root, "VISUALS")
        addSwitch(root, "HUD")
        addSwitch(root, "Coordinates")
        addSwitch(root, "Interface theme")

        addSection(root, "ABOUT")

        val info = TextView(this).apply {
            text = "VOINDEX Client\\nVersion 0.1.0\\nAndroid Edition"
            textSize = 14f
            setTextColor(Color.LTGRAY)
            setPadding(12, 12, 12, 12)
        }
        root.addView(info)

        setContentView(root)
    }

    private fun addSection(root: LinearLayout, name: String) {
        val text = TextView(this).apply {
            this.text = name
            textSize = 15f
            setTextColor(purple)
            typeface = Typeface.DEFAULT_BOLD
            setPadding(0, 28, 0, 10)
        }
        root.addView(text)
    }

    private fun addSwitch(root: LinearLayout, name: String) {
        val toggle = Switch(this).apply {
            text = name
            textSize = 16f
            setTextColor(Color.WHITE)
            setPadding(8, 12, 8, 12)
            setOnCheckedChangeListener { _, checked ->
                Toast.makeText(
                    this@MainActivity,
                    "$name: ${if (checked) "ON" else "OFF"}",
                    Toast.LENGTH_SHORT
                ).show()
            }
        }
        root.addView(toggle)
    }
}