package com.saw.asistente

import android.app.Activity
import android.os.Bundle
import android.widget.Button
import android.widget.TextView

class MainActivity : Activity() {
    private var count = 0L
    private lateinit var counterText: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        count = savedInstanceState?.getLong(STATE_COUNT) ?: 0L
        counterText = findViewById(R.id.counter_text)
        updateCounter()

        findViewById<Button>(R.id.add_button).setOnClickListener {
            count += 1
            updateCounter()
        }
    }

    override fun onSaveInstanceState(outState: Bundle) {
        outState.putLong(STATE_COUNT, count)
        super.onSaveInstanceState(outState)
    }

    private fun updateCounter() {
        counterText.text = getString(R.string.counter_value, count)
    }

    private companion object {
        const val STATE_COUNT = "counter_count"
    }
}
