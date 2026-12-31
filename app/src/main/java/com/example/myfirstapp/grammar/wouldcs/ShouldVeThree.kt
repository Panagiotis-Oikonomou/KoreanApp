package com.example.myfirstapp.grammar.wouldcs

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.myfirstapp.layouts.ConversationLayout
import com.example.myfirstapp.layouts.ExamplesLayout
import com.example.myfirstapp.layouts.StructureLayout
import com.example.myfirstapp.ui.theme.MyBackground

@Composable
fun ShouldVeThree() {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MyBackground)
            .verticalScroll(rememberScrollState())
            .padding(10.dp)
    ) {
        Spacer(modifier = Modifier.height(34.dp))

        Text(text = "Should've", fontSize = 30.sp, fontWeight = FontWeight.Bold)

        Spacer(modifier = Modifier.height(24.dp))

        Text(text = "Description", fontSize = 20.sp, fontWeight = FontWeight.Bold)

        Spacer(modifier = Modifier.height(8.dp))

        Text(
            text = "This grammar is used to use \"should\" in a scolding tone (it can only be used for someone else).",
            fontSize = 16.sp
        )

        Spacer(modifier = Modifier.height(20.dp))

        Text( text = "Structure", fontSize = 20.sp, fontWeight = FontWeight.Bold)

        Spacer(modifier = Modifier.height(8.dp))

        StructureLayout(
            listOf(
                "Verb stem-지 그랬다",
                "안 Verb stem-지 그랬다",
                "Verb stem-지 말지 그랬다",
                "For a more harsh \"shouldn't\"",
                "Verb-았/었어야지",
                "Verb-았/었야죠"
            )
        )

        Spacer(modifier = Modifier.height(20.dp))

        Text(text = "Examples", fontSize = 20.sp, fontWeight = FontWeight.Bold)

        Spacer(modifier = Modifier.height(8.dp))

        ConversationLayout(
            listOf("늦어서 죄송해요." to "Sorry for being late."),
            listOf("더 일찍 출발하지 그랬어요." to "You should have departed earlier.")
        )

        ConversationLayout(
            listOf("시험에 떨어졌어요." to "I failed the test."),
            listOf("더 공부하지 그랬어요." to "You should have studied more.")
        )

        ConversationLayout(
            listOf("잠이 안 와요." to "I can't fall asleep."),
            listOf("낮잠을 자지 말지 그랬어요." to "You shouldn't have taken a nap.")
        )

        ExamplesLayout(
            listOf(
                "나한테 미리 물어보지 그랬어요." to "You should have asked me in advance.",
                "조심하지 그랬어요." to "You should've been careful."
            )
        )

        Spacer(modifier = Modifier.height(20.dp))

        Text(text = "You can use Verb stem-았/었으면 좋았을 거다 to sound softer", fontSize = 20.sp, fontWeight = FontWeight.Bold)

        Spacer(modifier = Modifier.height(8.dp))

        ConversationLayout(
            listOf("시험에 떨어졌어요." to "I failed the test."),
            listOf("더 공부했으면 좋았을 거야." to "It would have been better if you had studied more.")
        )

        ConversationLayout(
            listOf("잠이 안 와요." to "I can't fall asleep."),
            listOf("낮잠을 자지 않았으면 좋았을텐데." to "I would have been nice if you hadn't taken a nap.")
        )

        Spacer(modifier = Modifier.height(16.dp))
    }
}