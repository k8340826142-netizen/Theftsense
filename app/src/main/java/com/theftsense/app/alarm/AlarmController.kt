package com.theftsense.app.alarm

import android.content.Context
import android.media.Ringtone
import android.media.RingtoneManager

class AlarmController {

    companion object {
        private var ringtone: Ringtone? = null
    }

    fun triggerAlarm(context: Context) {

        if (ringtone == null) {

            val notification =
                RingtoneManager.getDefaultUri(
                    RingtoneManager.TYPE_ALARM
                )

            ringtone =
                RingtoneManager.getRingtone(
                    context,
                    notification
                )
        }

        if (ringtone?.isPlaying != true) {
            ringtone?.play()
        }
    }

    fun stopAlarm() {
        ringtone?.stop()
        ringtone=null
    }
}