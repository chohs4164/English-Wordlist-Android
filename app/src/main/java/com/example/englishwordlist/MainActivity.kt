package com.example.englishwordlist

import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.englishwordlist.ui.theme.EnglishWordListTheme
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken
import java.io.IOException
import java.io.InputStream

class MainActivity : ComponentActivity() {

    private var wordList: List<Word> = emptyList()
    private lateinit var rememberedManager: RememberedWordsManager

    private fun loadWordsFromAsset(): List<Word> {
        val jsonString: String
        try {
            val inputStream: InputStream = assets.open("words.json")
            val size: Int = inputStream.available()
            val buffer = ByteArray(size)
            inputStream.read(buffer)
            inputStream.close()
            jsonString = String(buffer, Charsets.UTF_8)
        } catch (ioException: IOException) {
            ioException.printStackTrace()
            Log.e("MainActivity", "JSON 파일을 읽을 수 없습니다. assets/words.json을 확인하세요.")
            return emptyList()
        }

        val listType = object : TypeToken<List<Word>>() {}.type
        return Gson().fromJson(jsonString, listType)
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        rememberedManager = RememberedWordsManager(applicationContext)
        wordList = loadWordsFromAsset()
        enableEdgeToEdge()

        setContent {
            EnglishWordListTheme {
                if (wordList.isNotEmpty()) {
                    WordCardScreen(wordList = wordList, rememberedManager = rememberedManager)
                } else {
                    Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                        Text(
                            "단어장 데이터를 불러오지 못했습니다. JSON 파일을 확인하세요.",
                            modifier = Modifier
                                .padding(innerPadding)
                                .padding(16.dp)
                        )
                    }
                }
            }
        }
    }
}