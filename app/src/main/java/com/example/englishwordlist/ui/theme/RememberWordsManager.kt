package com.example.englishwordlist

import android.content.Context
import android.content.SharedPreferences

class RememberedWordsManager(context: Context) {
    private val prefs: SharedPreferences =
        context.getSharedPreferences("WordAppPrefs", Context.MODE_PRIVATE)

    private val KEY_REMEMBERED_IDS = "remembered_word_ids"

    fun toggleRemembered(wordId: Int, isRemembered: Boolean) {
        val currentIds = getRememberedIds().toMutableSet()
        val idString = wordId.toString()

        if (isRemembered) {
            currentIds.add(idString)
        } else {
            currentIds.remove(idString)
        }

        prefs.edit().putStringSet(KEY_REMEMBERED_IDS, currentIds).apply()
    }

    fun getRememberedIds(): Set<String> {
        return prefs.getStringSet(KEY_REMEMBERED_IDS, emptySet()) ?: emptySet()
    }

    fun isRemembered(wordId: Int): Boolean {
        return getRememberedIds().contains(wordId.toString())
    }
}