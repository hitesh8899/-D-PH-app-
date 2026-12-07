package com.ph.app

import android.app.Activity
import android.os.Bundle
import android.widget.TextView

class MainActivity : Activity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        TextView(this).apply {
            text = getString(R.string.app_name)
            textSize = 24f
            setPadding(32, 32, 32, 32)
        }.also(::setContentView)
    }
}
