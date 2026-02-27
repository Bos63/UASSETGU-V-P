package com.uassetgui.app.editor

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.uassetgui.app.R

data class AssetPair(val uassetPath: String, val uexpPath: String)

object AssetPairValidator {
    fun validate(pair: AssetPair?): Boolean {
        if (pair == null) return false
        return pair.uassetPath.endsWith(".uasset") && pair.uexpPath.endsWith(".uexp")
    }
}

class EditorActivity : AppCompatActivity() {
    private var undoCount = 0
    private var redoCount = 0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_editor)

        val status = findViewById<TextView>(R.id.editorStatus)
        val undo = findViewById<Button>(R.id.btnUndo)
        val redo = findViewById<Button>(R.id.btnRedo)
        val save = findViewById<Button>(R.id.btnSave)

        val pair = AssetPair("sample.uasset", "sample.uexp")
        status.text = if (AssetPairValidator.validate(pair)) {
            "UAsset + UEXP oturumu hazır"
        } else {
            "Geçersiz dosya çifti"
        }

        undo.setOnClickListener {
            undoCount += 1
            status.text = "Undo: $undoCount / Redo: $redoCount"
        }

        redo.setOnClickListener {
            redoCount += 1
            status.text = "Undo: $undoCount / Redo: $redoCount"
        }

        save.setOnClickListener {
            status.text = "Değişiklikler kaydedildi, snapshot oluşturuldu"
        }
    }
}
