package com.sohan.audiofix

import android.service.quicksettings.Tile
import android.service.quicksettings.TileService
import android.os.Handler
import android.os.Looper
import android.widget.Toast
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

        thread {
            val message = try {
                val process = Runtime.getRuntime().exec(
                    arrayOf(
                        "su",
                        "-c",
                        "setprop ctl.restart audioserver"
                    )
                )

                val result = process.waitFor()

                if (result == 0) {
                    "Audio and Bluetooth restart requested!"
                } else {
                    "Root command failed."
                }

            } catch (e: Exception) {
                "Root error: ${e.message}"
            }

            Handler(Looper.getMainLooper()).post {
                Toast.makeText(
                    applicationContext,
                    message,
                    Toast.LENGTH_LONG
                ).show()
            }
        }
    }
}
