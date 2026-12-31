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
fun ShouldVeTwo() {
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
            text = "This grammar point is used to express regret or wish about something that should have been done in the past."
                    + " It always implies \"I regret not doing verb\".",
            fontSize = 16.sp
        )

        Spacer(modifier = Modifier.height(20.dp))

        Text( text = "Structure", fontSize = 20.sp, fontWeight = FontWeight.Bold)

        Spacer(modifier = Modifier.height(8.dp))

        StructureLayout(
            listOf(
                "Verb stem-ㄹ/을 걸 그랬다",
                "안 Verb stem-ㄹ/을 걸 그랬다",
                "Verb stem-지 말걸 그랬다"
            )
        )

        Spacer(modifier = Modifier.height(20.dp))

        Text(text = "Examples", fontSize = 20.sp, fontWeight = FontWeight.Bold)

        Spacer(modifier = Modifier.height(8.dp))

        ConversationLayout(
            listOf("가게가 문을 닫았네요." to "The store is closed."),
            listOf("네. 좀 더 일찍 올 걸 그랬어요." to "Yeah. We should've come a little earlier. (As in, I regret not coming earlier)")
        )

        ExamplesLayout(
            listOf(
                "잠이 안 와요. 커피를 마시지 말걸 그랬어요." to "I can't fall asleep. I shouldn't have drunk coffee.",
                "시험에 떨어졌어요. 더 공부할 걸 그랬어요." to "I failed the test. I should have studied more.",
                "지갑이 없어졌어요. 거기에 두지 말 걸 그랬어요." to "I lost my wallet. I shouldn't have put it there.",
                "비가 오네요. 우산을 가져올 걸 그랬어요." to "It's raining. I should've brought an umbrella.",
                "딸이 화가 난 것 같아요. 소리 지르지 말 걸 그랬어요." to "I think my daughter is angry at me. I shouldn't have yelled.(regret)"
            )

        )

        Spacer(modifier = Modifier.height(16.dp))
    }
}