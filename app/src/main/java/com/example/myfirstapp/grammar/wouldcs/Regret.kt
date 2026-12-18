package com.example.myfirstapp.grammar.wouldcs

import androidx.compose.runtime.Composable
import com.example.myfirstapp.layouts.LearningPage

@Composable
fun Regret() {
    LearningPage(
        title = "Showing Regret",
        description = "This grammar is used to show regret about a past action or situation. You regret doing the action.",
        structure = listOf( "괜히 + Verb" ),
        examples = listOf(
            "괜히 기다렸어요." to "I regret waiting.",
            "그것 괜히 먹었어요." to "I regret eating that.",
            "그 영화를 괜히 봤어요." to "I regret watching that movie.",
        )
    )
}