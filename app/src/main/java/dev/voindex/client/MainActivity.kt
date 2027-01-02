
package dev.voindex.client

import android.app.Activity
import android.os.Bundle
import android.graphics.Color
import android.graphics.Typeface
import android.graphics.drawable.GradientDrawable
import android.view.View
import android.view.Gravity
import android.widget.*

class MainActivity : Activity() {

    private val purple = Color.rgb(175, 0, 255)
    private val bg = Color.rgb(12, 10, 17)
    private val panel = Color.rgb(25, 22, 31)
    private val muted = Color.rgb(160, 155, 170)

    private lateinit var root: LinearLayout
    private lateinit var sidebar: LinearLayout
    private lateinit var content: LinearLayout
    private lateinit var tabs: LinearLayout

    private var currentCategory = "Movement"
    private var currentTab = "Main"

    private val states = mutableMapOf<String, Boolean>()

    private val categories = listOf(
        "Movement", "Combat", "Building", "List",
        "Visuals", "Hotkeys", "Other", "Info"
    )

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(12, 20, 12, 12)
            setBackgroundColor(bg)
        }

        val header = TextView(this).apply {
            text = "VOINDEX CLIENT  •  BEDROCK"
            textSize = 17f
            gravity = Gravity.CENTER
            setTextColor(Color.WHITE)
            typeface = Typeface.DEFAULT_BOLD
            setPadding(8, 15, 8, 15)
            background = shape(panel, 12)
        }
        root.addView(header)

        val body = LinearLayout(this).apply {
            orientation = LinearLayout.HORIZONTAL
            setPadding(0, 12, 0, 0)
        }

        sidebar = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(4, 4, 4, 4)
            background = shape(panel, 12)
        }

        body.addView(sidebar, LinearLayout.LayoutParams(
            dp(112), -1
        ))

        val right = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(10, 4, 4, 4)
        }

        tabs = LinearLayout(this).apply {
            orientation = LinearLayout.HORIZONTAL
        }
        right.addView(tabs)

        val scroll = ScrollView(this)
        content = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(2, 12, 2, 12)
        }

        scroll.addView(content)
        right.addView(scroll, LinearLayout.LayoutParams(
            -1, 0, 1f
        ))

        body.addView(right, LinearLayout.LayoutParams(
            0, -1, 1f
        ))

        root.addView(body, LinearLayout.LayoutParams(
            -1, 0, 1f
        ))

        setContentView(root)
        showSidebar()
        showContent()
    }

    private fun dp(value: Int): Int =
        (value * resources.displayMetrics.density).toInt()

    private fun shape(color: Int, radius: Int): GradientDrawable {
        return GradientDrawable().apply {
            setColor(color)
            cornerRadius = dp(radius).toFloat()
            setStroke(dp(1), purple)
        }
    }

    private fun showSidebar() {
        sidebar.removeAllViews()

        categories.forEach { category ->
            val button = TextView(this).apply {
                text = category
                textSize = 13f
                gravity = Gravity.CENTER_VERTICAL
                setPadding(10, 13, 4, 13)
                typeface = Typeface.DEFAULT_BOLD
                setTextColor(
                    if (category == currentCategory) Color.WHITE else muted
                )

                if (category == currentCategory) {
                    background = shape(purple, 8)
                }

                setOnClickListener {
                    currentCategory = category
                    currentTab = "Main"
                    showSidebar()
                    showContent()
                }
            }

            sidebar.addView(button)
        }
    }

    private fun showContent() {
        tabs.removeAllViews()
        content.removeAllViews()

        val tabNames = when (currentCategory) {
            "Movement" -> listOf("Speed", "Other")
            "Combat" -> listOf("Players", "Mobs", "Other")
            "Building" -> listOf("Main")
            "List" -> listOf("All", "Friends", "Bots")
            "Visuals" -> listOf("Xray", "Free Camera", "Render", "UI")
            "Hotkeys" -> listOf("Main")
            "Other" -> listOf("Tweaks", "LAN", "Config")
            else -> listOf("Main")
        }

        tabNames.forEach { name ->
            val tab = TextView(this).apply {
                text = name
                textSize = 12f
                gravity = Gravity.CENTER
                setPadding(10, 9, 10, 9)
                setTextColor(Color.WHITE)
                background = shape(
                    if (currentTab == name) purple else panel, 8
                )

                setOnClickListener {
                    currentTab = name
                    showContent()
                }
            }

            val params = LinearLayout.LayoutParams(
                -2, -2
            )
            params.rightMargin = dp(5)
            tabs.addView(tab, params)
        }

        when (currentCategory) {
            "Movement" -> movement()
            "Combat" -> combat()
            "Building" -> building()
            "List" -> listSection()
            "Visuals" -> visuals()
            "Hotkeys" -> hotkeys()
            "Other" -> other()
            "Info" -> info()
        }
    }

    private fun heading(text: String) {
        val view = TextView(this).apply {
            this.text = text
            textSize = 15f
            setTextColor(purple)
            typeface = Typeface.DEFAULT_BOLD
            setPadding(4, 12, 4, 10)
        }
        content.addView(view)
    }

    private fun toggle(name: String) {
        val sw = Switch(this).apply {
            text = name
            textSize = 13f
            setTextColor(Color.WHITE)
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
            setPadding(12, 5, 12, 5)
            background = shape(panel, 10)
            addView(sw, LinearLayout.LayoutParams(-1, -2))
        }

        val params = LinearLayout.LayoutParams(-1, -2)
        params.bottomMargin = dp(8)
        content.addView(card, params)
    }

    private fun movement() {
        when (currentTab) {
            "Speed" -> {
                heading("Movement Speed")
                toggle("SpeedHack")
                toggle("No SlowDown")
                toggle("No Jump Delay")
            }
            else -> {
                heading("Movement")
                toggle("Ladder Fly")
                toggle("Noclip")
                toggle("Block Fly")
                toggle("Blink")
                toggle("OFF Drowning")
            }
        }
    }

    private fun combat() {
        when (currentTab) {
            "Players" -> {
                heading("Player Combat")
                toggle("KillAura")
                toggle("HitBox")
                toggle("Swing")
                toggle("Rotations")
                toggle("Hurt Check")
                toggle("Target Lock")
            }
            "Mobs" -> {
                heading("Mob Combat")
                toggle("MobAura")
                toggle("Mob Rotations")
                toggle("Mob Target Lock")
            }
            else -> {
                heading("Combat Options")
                toggle("Anti Bot")
                toggle("Creative/Spectator Check")
                toggle("Velocity")
                toggle("Anti Fireball")
            }
        }
    }

    private fun building() {
        heading("Building")
        toggle("Scaffold")
        toggle("No Break Delay")
        toggle("Auto Tool")
    }

    private fun listSection() {
        heading("Player List")
        toggle("Show Players")
        toggle("Show Friends")
        toggle("Show Bots")
        toggle("Anti Bot")
    }

private fun visuals() {
    when (currentTab) {
        "Xray" -> {
            heading("Xray")
            toggle("Xray")
            toggle("Xray Camera (Third Person)")
        }

        "Free Camera" -> {
            heading("Camera")
            toggle("Free Camera")
        }

        "Render" -> {
            heading("Render Settings")
            toggle("FullBright")
            toggle("Anti Invisible")
            toggle("Freelook")
            toggle("Zoom")
            toggle("No Blur")
            toggle("No Weather")
            toggle("No Fog")
            toggle("See Hidden Blocks")
        }

        else -> {
            heading("ESP")

            expandableSection("ESP PLAYER", listOf(
                "Enable ESP Player",
                "Player Box",
                "Player Line",
                "Player Distance",
                "Player Nametag",
                "Player Health"
            ))

            expandableSection("ESP BLOCKS", listOf(
                "Enable ESP Blocks",
                "Block Box",
                "Block Line"
            ))

            heading("Interface")
            toggle("HUD")
            toggle("Coordinates")
            toggle("FPS Counter")
        }
    }
}

private fun expandableSection(title: String, options: List<String>) {
    val expanded = states["section:$title"] ?: false

    val section = LinearLayout(this).apply {
        orientation = LinearLayout.VERTICAL
        background = shape(panel, 10)
    }

    val header = TextView(this).apply {
        text = title + if (expanded) "  ▼" else "  ▶"
        textSize = 13f
        gravity = Gravity.CENTER_VERTICAL
        typeface = Typeface.DEFAULT_BOLD
        setTextColor(Color.WHITE)
        setPadding(14, 15, 12, 15)

        setOnClickListener {
            states["section:$title"] = !(states["section:$title"] ?: false)
            showContent()
        }
    }

    section.addView(header)

    val optionsBox = LinearLayout(this).apply {
        orientation = LinearLayout.VERTICAL
        setPadding(8, 0, 8, 8)
        visibility = if (expanded) View.VISIBLE else View.GONE
    }

    options.forEach { option ->
        val sw = Switch(this).apply {
            text = option
            textSize = 13f
            setTextColor(Color.WHITE)
            isChecked = states[option] ?: false

            setOnCheckedChangeListener { _, checked ->
                states[option] = checked
                Toast.makeText(
                    this@MainActivity,
                    "$option: ${if (checked) "ON" else "OFF"}",
                    Toast.LENGTH_SHORT
                ).show()
            }
        }

        optionsBox.addView(sw)
    }

    section.addView(optionsBox)

    val params = LinearLayout.LayoutParams(-1, -2)
    params.bottomMargin = dp(8)
    content.addView(section, params)
}
    private fun hotkeys() {
        heading("Hotkeys")
        toggle("Enable Hotkeys")
        toggle("Show Key Bindings")
        toggle("Touch Controls")
    }

    private fun other() {
        when (currentTab) {
            "Tweaks" -> {
                heading("Tweaks")
                toggle("Fast Item Drop")
                toggle("Auto Fish")
                toggle("Instant Respawn")
                toggle("Inventory Cleaner")
            }
            "LAN" -> {
                heading("LAN Options")
                toggle("Server Blink")
                toggle("Stay Online In Background")
            }
            else -> {
                heading("Configuration")
                val button = TextView(this).apply {
                    text = "RESET SETTINGS"
                    textSize = 13f
                    gravity = Gravity.CENTER
                    setTextColor(Color.WHITE)
                    setPadding(12, 15, 12, 15)
                    background = shape(panel, 10)
                    setOnClickListener {
                        states.clear()
                        showContent()
                        Toast.makeText(
                            this@MainActivity,
                            "Settings reset",
                            Toast.LENGTH_SHORT
                        ).show()
                    }
                }
                content.addView(button)
            }
        }
    }

    private fun info() {
        heading("VOINDEX CLIENT")
        toggle("Show Build Information")

        val text = TextView(this).apply {
            text = "VOINDEX\nAndroid Edition\nMinecraft Bedrock UI Prototype\nVersion 0.4.0\n\nMenu inspired by Apollon Client."
            textSize = 14f
            setTextColor(Color.WHITE)
            setPadding(14, 18, 14, 18)
            background = shape(panel, 12)
        }
        content.addView(text)
    }
}
