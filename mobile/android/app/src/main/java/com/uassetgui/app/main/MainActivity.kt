package com.uassetgui.app.main

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity
import com.uassetgui.app.R
import com.uassetgui.app.editor.EditorActivity

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        findViewById<Button>(R.id.btnOpenEditor).setOnClickListener {
            startActivity(Intent(this, EditorActivity::class.java))
        }
    }
}
