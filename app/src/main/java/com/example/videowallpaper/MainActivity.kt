package com.example.videowallpaper

import android.app.Activity
import android.app.WallpaperManager
import android.content.ComponentName
import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.view.Gravity
import android.view.ViewGroup
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TextView
import android.widget.Toast

class MainActivity : Activity() {
    private lateinit var selectedText: TextView
    private lateinit var applyButton: Button
    private var selectedUri: Uri? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val prefs = getSharedPreferences(VideoWallpaperService.PREFS, MODE_PRIVATE)
        selectedUri = prefs.getString(VideoWallpaperService.KEY_VIDEO_URI, null)?.let(Uri::parse)

        val layout = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            gravity = Gravity.CENTER
            setPadding(32, 48, 32, 48)
        }

        val title = TextView(this).apply {
            text = "Sfondo Video"
            textSize = 28f
            gravity = Gravity.CENTER
        }
        val intro = TextView(this).apply {
            text = "Scegli un video dalla galleria e impostalo come sfondo animato."
            textSize = 16f
            gravity = Gravity.CENTER
            setPadding(0, 20, 0, 28)
        }
        selectedText = TextView(this).apply {
            textSize = 14f
            gravity = Gravity.CENTER
            setPadding(0, 0, 0, 24)
        }
        val chooseButton = Button(this).apply {
            text = "Scegli video"
            setOnClickListener { chooseVideo() }
        }
        applyButton = Button(this).apply {
            text = "Imposta come sfondo"
            isEnabled = selectedUri != null
            setOnClickListener { openWallpaperPicker() }
        }

        layout.addView(title, matchWrap())
        layout.addView(intro, matchWrap())
        layout.addView(selectedText, matchWrap())
        layout.addView(chooseButton, matchWrap())
        layout.addView(applyButton, matchWrap())
        setContentView(layout)
        updateSelectionLabel()
    }

    private fun matchWrap() = LinearLayout.LayoutParams(
        ViewGroup.LayoutParams.MATCH_PARENT,
        ViewGroup.LayoutParams.WRAP_CONTENT
    )

    private fun chooseVideo() {
        val intent = Intent(Intent.ACTION_OPEN_DOCUMENT).apply {
            addCategory(Intent.CATEGORY_OPENABLE)
            type = "video/*"
            addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION or Intent.FLAG_GRANT_PERSISTABLE_URI_PERMISSION)
        }
        startActivityForResult(intent, REQUEST_VIDEO)
    }

    @Deprecated("Uses the platform document picker to retain access to the chosen video")
    override fun onActivityResult(requestCode: Int, resultCode: Int, data: Intent?) {
        super.onActivityResult(requestCode, resultCode, data)
        if (requestCode == REQUEST_VIDEO && resultCode == RESULT_OK) {
            val uri = data?.data ?: return
            try {
                val flags = data.flags and Intent.FLAG_GRANT_READ_URI_PERMISSION
                contentResolver.takePersistableUriPermission(uri, flags)
            } catch (_: SecurityException) {
                // Some document providers grant a temporary rather than persistable permission.
            }
            selectedUri = uri
            getSharedPreferences(VideoWallpaperService.PREFS, MODE_PRIVATE)
                .edit().putString(VideoWallpaperService.KEY_VIDEO_URI, uri.toString()).apply()
            applyButton.isEnabled = true
            updateSelectionLabel()
        }
    }

    private fun updateSelectionLabel() {
        selectedText.text = if (selectedUri == null) {
            "Nessun video selezionato"
        } else {
            "Video selezionato ✓"
        }
    }

    private fun openWallpaperPicker() {
        if (selectedUri == null) {
            Toast.makeText(this, "Prima scegli un video", Toast.LENGTH_SHORT).show()
            return
        }
        val intent = Intent(WallpaperManager.ACTION_CHANGE_LIVE_WALLPAPER).apply {
            putExtra(
                WallpaperManager.EXTRA_LIVE_WALLPAPER_COMPONENT,
                ComponentName(this@MainActivity, VideoWallpaperService::class.java)
            )
        }
        startActivity(intent)
    }

    companion object { private const val REQUEST_VIDEO = 1001 }
}
