package com.payschool.pos.util

import android.content.Context
import androidx.security.crypto.EncryptedSharedPreferences
import androidx.security.crypto.MasterKey
import java.security.MessageDigest

object PinManager {
    private const val PREFS = "payschool_sec"
    private const val KEY = "pin_h"

    private fun prefs(ctx: Context) = EncryptedSharedPreferences.create(
        ctx,
        PREFS,
        MasterKey.Builder(ctx).setKeyScheme(MasterKey.KeyScheme.AES256_GCM).build(),
        EncryptedSharedPreferences.PrefKeyEncryptionScheme.AES256_SIV,
        EncryptedSharedPreferences.PrefValueEncryptionScheme.AES256_GCM
    )

    private fun sha256(s: String): String {
        val md = MessageDigest.getInstance("SHA-256")
        val bytes = md.digest(s.toByteArray())
        return bytes.joinToString("") { "%02x".format(it) }
    }

    fun hash(pin: String): String = sha256("psalt-" + pin)

    fun verify(pin: String): Boolean {
        // For demo, accept "1234" by default when not set yet.
        val ctx = AppCtx.get()
        val p = prefs(ctx)
        val stored = p.getString(KEY, null) ?: run {
            val h = hash("1234")
            p.edit().putString(KEY, h).apply()
            h
        }
        return stored == hash(pin)
    }

    fun set(pin: String) {
        val ctx = AppCtx.get()
        prefs(ctx).edit().putString(KEY, hash(pin)).apply()
    }
}