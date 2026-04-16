package com.skyza.mi_push

import android.content.Context

internal object MiPushCache {
    private const val PREFS_NAME = "com.skyza.mi_push"
    private const val KEY_REG_ID = "reg_id"

    fun saveRegId(context: Context?, regId: String) {
        if (context == null || regId.isBlank()) {
            return
        }

        context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
            .edit()
            .putString(KEY_REG_ID, regId)
            .apply()
    }

    fun getRegId(context: Context?): String {
        if (context == null) {
            return ""
        }

        return context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
            .getString(KEY_REG_ID, "")
            .orEmpty()
    }
}