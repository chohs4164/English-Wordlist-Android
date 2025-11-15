package com.example.englishwordlist

data class Word(
    // 단어 고유 번호
    val id: Int,
    // 실제 영단어
    val word: String,
    // 단어의 품사
    val part_of_speech: String,
    // 단어의 한국어 뜻
    val meaning: String,
    // 단어가 사용된 예문
    val example_sentence: String,
    // 동의어 정보
    val synonyms: String,
    // 반의어 정보
    val antonyms: String
)