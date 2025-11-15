package com.example.englishwordlist

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Clear
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Divider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.englishwordlist.ui.theme.formatExampleSentence

@Composable
fun WordFlashCard(
    word: Word?,
    isMeaningVisible: Boolean,
    onCardClick: () -> Unit,
    modifier: Modifier = Modifier,
    isRemembered: Boolean,
    onToggleRemembered: (Boolean) -> Unit
) {
    Card(
        modifier = modifier
            .fillMaxWidth()
            .clickable(onClick = onCardClick),
        shape = RoundedCornerShape(12.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 8.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            if (word != null) {
                // 북마크 버튼
                IconButton(
                    onClick = { onToggleRemembered(!isRemembered) },
                    modifier = Modifier
                        .align(Alignment.End)
                        .padding(top = 0.dp, end = 0.dp)
                ) {
                    Icon(
                        imageVector = if (isRemembered) Icons.Filled.Star else Icons.Filled.Clear,
                        contentDescription = "Remember Word",
                        tint = if (isRemembered) Color(0xFFFFC107) else Color.Red
                    )
                }

                // 1. 단어 (Word)
                Text(
                    text = word.word,
                    fontSize = 32.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.Black
                )

                Spacer(modifier = Modifier.height(8.dp))

                // 2. 품사 (Part of Speech)
                Text(
                    text = "(${word.part_of_speech})",
                    fontSize = 18.sp,
                    color = Color.Gray
                )

                Spacer(modifier = Modifier.height(24.dp))
                Divider(
                    modifier = Modifier.width(100.dp),
                    thickness = 1.dp,
                    color = Color.LightGray
                )
                Spacer(modifier = Modifier.height(24.dp))

                // 3. 뜻 (Meaning) - AnimatedVisibility로 페이드 효과 적용
                AnimatedVisibility(
                    visible = isMeaningVisible,
                    enter = fadeIn(animationSpec = tween(500)),
                    exit = fadeOut(animationSpec = tween(500))
                ) {
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Text(
                            text = word.meaning,
                            fontSize = 24.sp,
                            color = Color(0xFF1E88E5),
                            fontWeight = FontWeight.SemiBold
                        )
                        Spacer(modifier = Modifier.height(24.dp))

                        // 4. 예문 및 동의어 (추가 정보)
                        Text(
                            text = formatExampleSentence(word.example_sentence, word.word),
                            fontSize = 16.sp,
                            color = Color.DarkGray,
                            modifier = Modifier.padding(horizontal = 16.dp),
                            textAlign = TextAlign.Center,
                            fontStyle = FontStyle.Italic
                        )
                        Spacer(modifier = Modifier.height(8.dp))

                        // 동의어 표시
                        if (word.synonyms.isNotBlank()) {
                            Text(
                                text = "동의어: ${word.synonyms}",
                                fontSize = 14.sp,
                                color = Color.DarkGray
                            )
                            Spacer(modifier = Modifier.height(4.dp))
                        }

                        // 반의어 표시
                        if (word.antonyms.isNotBlank()) {
                            Text(
                                text = "반의어: ${word.antonyms}",
                                fontSize = 14.sp,
                                color = Color.DarkGray
                            )
                        }
                    }
                }

                // 3-2. 뜻이 가려져 있을 때 표시되는 힌트
                if (!isMeaningVisible && word != null) {
                    Text(
                        text = "👆 탭하거나 '뜻 보기' 버튼을 누르세요",
                        fontSize = 16.sp,
                        color = Color.DarkGray
                    )
                }
            } else {
                Text(text = "단어 목록을 불러올 수 없습니다.", color = Color.Red)
            }
        }
    }
}
