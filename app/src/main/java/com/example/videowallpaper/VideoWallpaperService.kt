package com.example.videowallpaper

import android.service.wallpaper.WallpaperService
import android.media.MediaPlayer
import android.net.Uri
import android.view.SurfaceHolder
import android.util.Log
class VideoWallpaperService : WallpaperService() {
    override fun onCreateEngine(): Engine = VideoEngine()

    inner class VideoEngine : Engine() {
        private var player: MediaPlayer? = null
        private var visible = false

        override fun onSurfaceCreated(holder: SurfaceHolder) {
            super.onSurfaceCreated(holder)
            startVideo(holder)
        }

        override fun onSurfaceDestroyed(holder: SurfaceHolder) {
            stopVideo()
            super.onSurfaceDestroyed(holder)
        }

        override fun onVisibilityChanged(isVisible: Boolean) {
            visible = isVisible
            val current = player ?: return
            if (isVisible) {
                if (current.isPlaying.not()) {
                    try { current.start() } catch (_: IllegalStateException) { }
                }
            } else if (current.isPlaying) {
                current.pause()
            }
        }

        override fun onDestroy() {
            stopVideo()
            super.onDestroy()
        }

        private fun startVideo(holder: SurfaceHolder) {
            stopVideo()
            val rawUri = getSharedPreferences(PREFS, MODE_PRIVATE).getString(KEY_VIDEO_URI, null)
                ?: return
            val media = MediaPlayer()
            player = media
            try {
                media.setSurface(holder.surface)
                media.isLooping = true
                media.setVolume(0f, 0f)
                media.setDataSource(this@VideoWallpaperService, Uri.parse(rawUri))
                media.setVideoScalingMode(MediaPlayer.VIDEO_SCALING_MODE_SCALE_TO_FIT_WITH_CROPPING)
                media.setOnPreparedListener { mp ->
                    if (visible) mp.start()
                }
                media.setOnErrorListener { _, what, extra ->
                    Log.e("VideoWallpaper",
                          "Errore MediaPlayer: what=$what, extra=$extra")
                    stopVideo()
                    true
                }
                media.prepareAsync()
            } catch (_: Exception) {
                stopVideo()
            }
        }

        private fun stopVideo() {
            val old = player ?: return
            player = null
            try { old.setOnPreparedListener(null); old.setOnErrorListener(null); old.reset() } catch (_: Exception) { }
            try { old.release() } catch (_: Exception) { }
        }
    }

    companion object {
        const val PREFS = "video_wallpaper_prefs"
        const val KEY_VIDEO_URI = "video_uri"
    }
}
