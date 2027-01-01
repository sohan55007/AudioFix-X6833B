package com.sohan.audiofix

import android.service.quicksettings.Tile
import android.service.quicksettings.TileService
import android.os.Handler
import android.os.Looper
import android.widget.Toast
import java.io.BufferedReader
import java.io.InputStreamReader
import kotlin.concurrent.thread

class AudioFixTileService : TileService() {
    override fun onStartListening() {
        super.onStartListening()
        qsTile?.apply {
            label = "Fix Audio"
            state = Tile.STATE_INACTIVE
            updateTile()
        }
    }

    override fun onClick() {
        super.onClick()
        qsTile?.apply {
            state = Tile.STATE_ACTIVE
            updateTile()
        }
        thread {
            var message = "Audio restart command sent."
            try {
                val process = Runtime.getRuntime().exec(arrayOf("su", "-c", "setprop ctl.restart audioserver"))
                val exitCode = process.waitFor()
                message = if (exitCode == 0) "Audio service restarted." else "Root command failed (code $exitCode)."
            } catch (e: Exception) {
                message = "Could not run root command: ${e.message}"
            }
            Handler(Looper.getMainLooper()).post {
                Toast.makeText(applicationContext, message, Toast.LENGTH_LONG).show()
                qsTile?.apply {
                    state = Tile.STATE_INACTIVE
                    updateTile()
                }
            }
        }
    }
}
