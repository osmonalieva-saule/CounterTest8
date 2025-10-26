package com.example.myapplication

import android.content.Context
import android.content.SharedPreferences
import androidx.core.content.edit

class CounterPrefs(context: Context) {

    private val prefs: SharedPreferences =
        context.getSharedPreferences(AppKey.PREF_NAME, Context.MODE_PRIVATE)

    fun saveCounter(value: Int) {
        prefs.edit {
            putInt(AppKey.KEY_COUNTER, value)
        }
    }

    fun getCounter(): Int {
        return prefs.getInt(AppKey.KEY_COUNTER, 0)
    }
}