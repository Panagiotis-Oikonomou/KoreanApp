package com.example.myfirstapp.grammar.makesentence

import androidx.compose.runtime.Composable
import com.example.myfirstapp.layouts.LearningPage

@Composable
fun DoingAfterRealization() {
    LearningPage(
        title = "After Doing Something, I Realized...",
        description = "This grammar is used when you do something and after the action is completed you realized or made a discovery.",
        structure = listOf("Verb stem + 고 보니"),
        examples = listOf(
            "먹고 보니 너무 매웠어요." to "After eating it, I realized it was really spicy.",
            "한국에 와서 살고 보니 좋은 점이 많아요." to "Now that I've come to Korea and lived here, I've realized there are many good things about it.",
            "친구를 만나고 보니 기분이 좋아졌어요." to "After meeting my friend, I realized I felt better.",
            "사진을 찍고 보니 눈을 감았어요." to "After taking the picture, I noticed that my eyes were closed."
        )
    )
}