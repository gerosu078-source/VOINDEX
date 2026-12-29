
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
    private val bgColor = Color.rgb(13, 12, 20)
    private val panelColor = Color.rgb(30, 27, 39)

    private lateinit var root: LinearLayout
    private lateinit var content: LinearLayout
    private val states = mutableMapOf<String, Boolean>()

    private var currentTab = "PLAYER"

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(18, 30, 18, 20)
            setBackgroundColor(bgColor)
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

        val tabs = LinearLayout(this).apply {
            orientation = LinearLayout.HORIZONTAL
            setPadding(0, 25, 0, 15)
        }

        listOf("PLAYER", "VISUALS", "ABOUT").forEach { tab ->
            val button = TextView(this).apply {
                text = tab
                textSize = 13f
                gravity = Gravity.CENTER
                typeface = Typeface.DEFAULT_BOLD
                setPadding(10, 14, 10, 14)
                setOnClickListener {
                    currentTab = tab
                    showTab()
                }
            }

            tabs.addView(
                button,
                LinearLayout.LayoutParams(0, -2, 1f)
            )
        }

        root.addView(tabs)

        content = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
        }
        root.addView(content)

        setContentView(root)
        showTab()
    }

    private fun showTab() {
        content.removeAllViews()

        when (currentTab) {
            "PLAYER" -> {
                addSection("PLAYER")
                addSwitch("Sprint")
                addSwitch("Toggle Sneak")
                addSwitch("Auto Jump")
                addSwitch("No Slow")
            }

            "VISUALS" -> {
                addSection("VISUALS")
                addSwitch("HUD")
                addSwitch("Coordinates")
                addSwitch("FPS Counter")
                addSwitch("Interface theme")
            }

            "ABOUT" -> {
                addSection("ABOUT")
                addInfo("VOINDEX Client")
                addInfo("Version 0.2.0")
                addInfo("Minecraft Bedrock Edition")
                addInfo("Android Edition")
                addInfo("Made with VOINDEX")
            }
        }
    }

    private fun addSection(name: String) {
        val section = TextView(this).apply {
            text = name
            textSize = 18f
            setTextColor(purple)
            typeface = Typeface.DEFAULT_BOLD
            setPadding(0, 15, 0, 18)
        }
        content.addView(section)
    }

    private fun addSwitch(name: String) {
        val toggle = Switch(this).apply {
            text = name
            textSize = 16f
            setTextColor(Color.WHITE)
            setPadding(8, 12, 8, 12)
            isChecked = states[name] ?: false

            setOnCheckedChangeListener { _, checked ->
                states[name] = checked
                Toast.makeText(
                    this@MainActivity,
                    "$name: ${if (checked) "ON" else "OFF"}",
                    Toast.LENGTH_SHORT
                ).show()
            }
        }

        val card = LinearLayout(this).apply {
            setBackgroundColor(panelColor)
            setPadding(10, 2, 10, 2)
            addView(
                toggle,
                LinearLayout.LayoutParams(-1, -2)
            )
        }

        val params = LinearLayout.LayoutParams(-1, -2)
        params.bottomMargin = 10
        content.addView(card, params)
    }

    private fun addInfo(value: String) {
        val info = TextView(this).apply {
            text = value
            textSize = 15f
            setTextColor(Color.LTGRAY)
            setPadding(12, 12, 12, 12)
        }
        content.addView(info)
    }
}
