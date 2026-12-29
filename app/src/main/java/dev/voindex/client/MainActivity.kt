
package dev.voindex.client

import android.app.Activity
import android.os.Bundle
import android.graphics.Color
import android.graphics.Typeface
import android.graphics.drawable.GradientDrawable
import android.view.Gravity
import android.widget.LinearLayout
import android.widget.TextView
import android.widget.Switch
import android.widget.Toast

class MainActivity : Activity() {

    private val purple = Color.rgb(155, 90, 255)
    private val bgColor = Color.rgb(13, 12, 20)
    private val panelColor = Color.rgb(30, 27, 39)
    private val muted = Color.rgb(145, 140, 160)

    private lateinit var root: LinearLayout
    private lateinit var content: LinearLayout
    private lateinit var tabs: LinearLayout

    private val states = mutableMapOf<String, Boolean>()
    private val tabButtons = mutableMapOf<String, TextView>()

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
            textSize = 11f
            setTextColor(muted)
            gravity = Gravity.CENTER
        }
        root.addView(subtitle)

        tabs = LinearLayout(this).apply {
            orientation = LinearLayout.HORIZONTAL
            setPadding(0, 25, 0, 18)
        }

        listOf("PLAYER", "VISUALS", "ABOUT").forEach { tab ->
            val button = TextView(this).apply {
                text = tab
                textSize = 12f
                gravity = Gravity.CENTER
                typeface = Typeface.DEFAULT_BOLD
                setPadding(8, 14, 8, 14)

                setOnClickListener {
                    currentTab = tab
                    updateTabs()
                    showTab()
                }
            }

            tabButtons[tab] = button
            tabs.addView(button, LinearLayout.LayoutParams(0, -2, 1f))
        }

        root.addView(tabs)

        content = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
        }

        root.addView(content)

        setContentView(root)

        updateTabs()
        showTab()
    }

    private fun updateTabs() {
        tabButtons.forEach { (name, button) ->
            if (name == currentTab) {
                button.setTextColor(Color.WHITE)
                button.background = rounded(purple, 14)
            } else {
                button.setTextColor(muted)
                button.background = rounded(panelColor, 14)
            }
        }
    }

    private fun rounded(color: Int, radius: Int): GradientDrawable {
        return GradientDrawable().apply {
            setColor(color)
            cornerRadius = radius * resources.displayMetrics.density
        }
    }

    private fun showTab() {
        content.removeAllViews()

        when (currentTab) {
            "PLAYER" -> {
                addSection("PLAYER", "Movement and gameplay")
                addSwitch("Sprint")
                addSwitch("Toggle Sneak")
                addSwitch("Auto Jump")
                addSwitch("No Slow")
            }

            "VISUALS" -> {
                addSection("VISUALS", "Interface and information")
                addSwitch("HUD")
                addSwitch("Coordinates")
                addSwitch("FPS Counter")
                addSwitch("Interface theme")
            }

            "ABOUT" -> {
                addSection("ABOUT", "Information about this client")
                addInfo("VOINDEX Client")
                addInfo("Version 0.3.0")
                addInfo("Minecraft Bedrock Edition")
                addInfo("Android Edition")
                addInfo("Made with VOINDEX")
            }
        }
    }

    private fun addSection(name: String, description: String) {
        val section = TextView(this).apply {
            text = name
            textSize = 20f
            setTextColor(purple)
            typeface = Typeface.DEFAULT_BOLD
            setPadding(2, 12, 0, 4)
        }
        content.addView(section)

        val desc = TextView(this).apply {
            text = description
            textSize = 12f
            setTextColor(muted)
            setPadding(2, 0, 0, 16)
        }
        content.addView(desc)
    }

    private fun addSwitch(name: String) {
        val toggle = Switch(this).apply {
            text = name
            textSize = 15f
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
            setBackground(rounded(panelColor, 16))
            setPadding(12, 3, 12, 3)
            addView(toggle, LinearLayout.LayoutParams(-1, -2))
        }

        val params = LinearLayout.LayoutParams(-1, -2)
        params.bottomMargin = 12
        content.addView(card, params)
    }

    private fun addInfo(value: String) {
        val info = TextView(this).apply {
            text = value
            textSize = 14f
            setTextColor(Color.WHITE)
            setPadding(14, 15, 14, 15)
            background = rounded(panelColor, 16)
        }

        val params = LinearLayout.LayoutParams(-1, -2)
        params.bottomMargin = 10
        content.addView(info, params)
    }
}
