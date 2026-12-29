
package com.luma.controller

import android.app.Activity
import android.os.Bundle
import android.graphics.Color
import android.view.Gravity
import android.widget.*

class MainActivity : Activity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val layout = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            gravity = Gravity.CENTER
            setPadding(28, 40, 28, 40)
            setBackgroundColor(Color.rgb(10, 10, 12))
        }

        val title = TextView(this).apply {
            text = "L U M A"
            textSize = 34f
            setTextColor(Color.WHITE)
            gravity = Gravity.CENTER
        }

        val subtitle = TextView(this).apply {
            text = "MECHANICAL LIGHT CONTROL"
            textSize = 12f
            setTextColor(Color.LTGRAY)
            gravity = Gravity.CENTER
        }

        val status = TextView(this).apply {
            text = "LIGHT CONTROL PANEL"
            textSize = 16f
            setTextColor(Color.WHITE)
            gravity = Gravity.CENTER
        }

        val toggle = Button(this).apply {
            text = "LIGHT ON / OFF"
        }

        val effects = listOf(
            "Breathing", "Blinking", "Meteor",
            "Rhythm", "Notification"
        )

        val spinner = Spinner(this).apply {
            adapter = ArrayAdapter(
                this@MainActivity,
                android.R.layout.simple_spinner_dropdown_item,
                effects
            )
        }

        layout.addView(title)
        layout.addView(subtitle)
        layout.addView(status)
        layout.addView(toggle)
        layout.addView(spinner)

        setContentView(layout)
    }
}
