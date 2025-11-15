package com.example.englishwordlist

import FilterTabs
import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.ExperimentalAnimationApi
import androidx.compose.animation.SizeTransform
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInHorizontally
import androidx.compose.animation.slideOutHorizontally
import androidx.compose.animation.with
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.englishwordlist.ui.theme.EnglishWordListTheme
import com.example.englishwordlist.ui.theme.FilterState


@OptIn(ExperimentalAnimationApi::class)
@Composable
fun WordCardScreen(wordList: List<Word>, rememberedManager: RememberedWordsManager) {
    var currentFilter by remember { mutableStateOf(FilterState.ALL) }

    val filteredWords = remember(wordList, currentFilter, rememberedManager.getRememberedIds()) {
        when (currentFilter) {
            FilterState.ALL -> wordList
            FilterState.REMEMBERED -> wordList.filter { rememberedManager.isRemembered(it.id) }
            FilterState.FORGET -> wordList.filter { !rememberedManager.isRemembered(it.id) }
        }
    }

    var currentWordIndex by remember(currentFilter) { mutableStateOf(0) }
    var isMeaningVisible by remember { mutableStateOf(false) }
    var isCurrentWordRemembered by remember { mutableStateOf(false) }

    LaunchedEffect(currentWordIndex, currentFilter, filteredWords.size) {
        val currentWordId = filteredWords.getOrNull(currentWordIndex)?.id ?: -1
        isCurrentWordRemembered = rememberedManager.isRemembered(currentWordId)
        isMeaningVisible = false
    }

    val isListEmpty = filteredWords.isEmpty()

    Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            // 🔴 [수정] verticalArrangement = Arrangement.SpaceBetween 삭제
        ) {
            // 필터 탭
            FilterTabs(
                // 🔴 [수정] modifier = Modifier.weight(1f) 삭제
                currentFilter = currentFilter,
                onFilterChange = { newFilter ->
                    currentFilter = newFilter
                }
            )
            Spacer(modifier = Modifier.height(16.dp))

            // 단어 카드 영역
            if (isListEmpty) {
                Card(
                    modifier = Modifier
                        .weight(1f)
                        .fillMaxWidth(),
                    colors = CardDefaults.cardColors(
                        containerColor = Color.LightGray.copy(alpha = 0.3f)
                    )
                ) {
                    Column(
                        modifier = Modifier.fillMaxSize(),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.Center
                    ) {
                        Text(
                            text = "해당 필터에 맞는 단어가 없습니다.",
                            color = Color.DarkGray
                        )
                    }
                }
            } else {
                AnimatedContent(
                    targetState = currentWordIndex,
                    transitionSpec = {
                        if (targetState > initialState) {
                            slideInHorizontally { it } + fadeIn() with
                                    slideOutHorizontally { -it } + fadeOut()
                        } else {
                            slideInHorizontally { -it } + fadeIn() with
                                    slideOutHorizontally { it } + fadeOut()
                        }.using(SizeTransform(clip = false))
                    },
                    label = "WordCardTransition",
                    // 🔴 [수정] 카드 영역이 공간을 채우도록 weight(1f) 추가
                    modifier = Modifier.weight(1f)
                ) { targetIndex ->
                    WordFlashCard(
                        word = filteredWords.getOrNull(targetIndex),
                        isMeaningVisible = isMeaningVisible,
                        onCardClick = { isMeaningVisible = !isMeaningVisible },
                        modifier = Modifier.fillMaxSize(),
                        isRemembered = isCurrentWordRemembered,
                        onToggleRemembered = { newStatus ->
                            val wordId = filteredWords[targetIndex].id
                            rememberedManager.toggleRemembered(wordId, newStatus)
                            isCurrentWordRemembered = newStatus
                        }
                    )
                }
            }

            // 네비게이션 버튼 영역
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 16.dp),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Button(
                    onClick = { if (currentWordIndex > 0) currentWordIndex-- },
                    enabled = currentWordIndex > 0 && !isListEmpty,
                    modifier = Modifier
                        .weight(1f)
                        .padding(start = 2.dp)
                ) {
                    Text(text = "이전 단어")
                }

                Button(
                    onClick = { isMeaningVisible = !isMeaningVisible },
                    enabled = !isListEmpty,
                    modifier = Modifier
                        .weight(1f)
                        .padding(start = 2.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = if (isMeaningVisible) Color(0xFFE57373)
                        else Color(0xFF4DB6AC)
                    )
                ) {
                    Text(if (isMeaningVisible) "뜻 숨기기" else "뜻 보기")
                }

                Button(
                    onClick = {
                        if (currentWordIndex < filteredWords.size - 1) currentWordIndex++
                    },
                    enabled = currentWordIndex < filteredWords.size - 1 && !isListEmpty,
                    modifier = Modifier
                        .weight(1f)
                        .padding(start = 2.dp)
                ) {
                    Text("다음 단어")
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun WordCardScreenPreview() {
    val previewWordList = listOf(
        Word(
            id = 1,
            word = "ANNOUNCE",
            part_of_speech = "V",
            meaning = "발표하다, 알리다",
            example_sentence = "The CEO will announce the merger details on Friday.",
            synonyms = "declare, state",
            antonyms = "conceal"
        ),
        Word(
            id = 2,
            word = "EFFICIENT",
            part_of_speech = "Adj",
            meaning = "효율적인, 유능한",
            example_sentence = "The new system is more efficient at tracking inventory.",
            synonyms = "productive, streamlined",
            antonyms = "inefficient"
        )
    )

    EnglishWordListTheme {
        WordCardScreen(
            wordList = previewWordList,
            rememberedManager = RememberedWordsManager(LocalContext.current)
        )
    }
}