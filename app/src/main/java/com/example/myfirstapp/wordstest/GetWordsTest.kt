package com.example.myfirstapp.wordstest

data class Items(
    var korean: String,
    var english: String,
    val textfield: String
)

fun getWordsTest(): List<Items> {
    return listOf(
        Items("ddd", "dd", ""),
        Items("aaa", "ffk", ""),
        Items("aaa", "ffk", ""),
        Items("aaa", "ffk", ""),
        Items("aaa", "ffk", ""),
        Items("aaa", "ffk", ""),
        Items("aaa", "ffk", ""),
        Items("fff", "kk", "")
    )
}