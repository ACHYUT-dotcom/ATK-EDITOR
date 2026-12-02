
package com.atk.editor

import android.app.Activity
import android.os.Bundle
import android.content.Intent
import android.net.Uri
import android.widget.*
import android.view.Gravity
import android.graphics.Color

class MainActivity : Activity() {

    private lateinit var preview: TextView
    private val PICK_VIDEO = 100

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(20, 30, 20, 20)
            setBackgroundColor(Color.rgb(15, 15, 25))
        }

        val title = TextView(this).apply {
            text = "⚡ ATK EDITOR"
            textSize = 28f
            setTextColor(Color.WHITE)
            gravity = Gravity.CENTER
        }
        root.addView(title)

        preview = TextView(this).apply {
            text = "🎬\n\nYour Video Preview"
            textSize = 22f
            gravity = Gravity.CENTER
            setTextColor(Color.WHITE)
            setBackgroundColor(Color.rgb(35, 35, 50))
        }

        root.addView(preview, LinearLayout.LayoutParams(
            -1, 0, 1f
        ))

        addButton(root, "📂 Import Video") {
            val intent = Intent(Intent.ACTION_GET_CONTENT).apply {
                type = "video/*"
            }
            startActivityForResult(intent, PICK_VIDEO)
        }

        addButton(root, "✂️ Trim Video") {
            preview.text = "Trim feature coming next!"
        }

        addButton(root, "🎵 Add Music") {
            preview.text = "Music feature coming next!"
        }

        addButton(root, "✨ Effects") {
            preview.text = "Effects feature coming next!"
        }

        addButton(root, "🚀 ATK EDITOR") {
            preview.text = "Welcome to ATK EDITOR!"
        }

        setContentView(root)
    }

    private fun addButton(
        root: LinearLayout,
        label: String,
        action: () -> Unit
    ) {
        val button = Button(this).apply {
            text = label
            textSize = 16f
            setOnClickListener { action() }
        }
        root.addView(button)
    }

    @Deprecated("Deprecated in Android")
    override fun onActivityResult(
        requestCode: Int,
        resultCode: Int,
        data: Intent?
    ) {
        super.onActivityResult(requestCode, resultCode, data)

        if (requestCode == PICK_VIDEO &&
            resultCode == RESULT_OK &&
            data?.data != null
        ) {
            preview.text = "✅ Video Selected!\n${data.data}"
        }
    }
}
