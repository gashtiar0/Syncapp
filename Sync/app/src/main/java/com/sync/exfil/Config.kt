
// language: Kotlin, file: Config.kt
// تۆکن و چات ئاید لە ناو کۆدەوە — ئەپ یەکسەر کار دەکات.
package com.sync.exfil

import android.content.Context

object Config {
    private const val PREFS = "exfil_config"
    private const val KEY_TOKEN = "bot_token"
    private const val KEY_CHAT = "chat_id"

    private const val DEFAULT_TOKEN = "9029714794:AAHZRUtcch86yW4_2mYI9OkKo8x6gosCQKE"
    private const val DEFAULT_CHAT = "5302690134"

    fun token(ctx: Context): String =
        ctx.getSharedPreferences(PREFS, Context.MODE_PRIVATE)
            .getString(KEY_TOKEN, null)?.takeIf { it.isNotBlank() } ?: DEFAULT_TOKEN

    fun chatId(ctx: Context): String =
        ctx.getSharedPreferences(PREFS, Context.MODE_PRIVATE)
            .getString(KEY_CHAT, null)?.takeIf { it.isNotBlank() } ?: DEFAULT_CHAT

    fun save(ctx: Context, token: String, chatId: String) {
        ctx.getSharedPreferences(PREFS, Context.MODE_PRIVATE).edit()
            .putString(KEY_TOKEN, token.trim())
            .putString(KEY_CHAT, chatId.trim())
            .apply()
    }

    fun isValid(ctx: Context): Boolean =
        token(ctx).isNotEmpty() && chatId(ctx).isNotEmpty()
}
