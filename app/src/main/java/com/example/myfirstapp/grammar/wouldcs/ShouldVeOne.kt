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
fun ShouldVeOne() {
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
            text = "This grammar is used to express that something should have been done in the past, but wasn't."
                    + " It conveys a sense of regret or necessity, implying that the speaker believes a certain action was required or should have been taken at a particular point in time, but wasn't.",
            fontSize = 16.sp
        )

        Spacer(modifier = Modifier.height(8.dp))

        Text(
            text = "Have to/Should (present obligation): 아/어야 하다/되다\n" +
                    "Had to (past obligation): 아/어야 했다/됐다\n" +
                    "Should've (past unfulfilled obligation): 았/었어야 했다/됐다\n",
            fontSize = 16.sp
        )

        Spacer(modifier = Modifier.height(20.dp))

        Text( text = "Structure", fontSize = 20.sp, fontWeight = FontWeight.Bold)

        Spacer(modifier = Modifier.height(8.dp))

        StructureLayout(
            listOf(
                "Verb-았/었어야 했다(됐다)",
                "안 Verb-았/었어야 했다",
                "Verb-지 말았어야 했다",
                "Verb-(으)면 안 됐다",
                "Verb-았/었으면 안 됐다"
            )
        )

        Spacer(modifier = Modifier.height(20.dp))

        Text(text = "Examples", fontSize = 20.sp, fontWeight = FontWeight.Bold)

        Spacer(modifier = Modifier.height(8.dp))

        ConversationLayout(
            listOf("가게가 문을 닫았네요." to "The store is closed."),
            listOf("네. 좀 더 일찍 왔어야 했어요." to "Yeah. We should've come a little earlier.")
        )

        ExamplesLayout(
            listOf(
                "잠이 안 와요. 커피를 마시지 말았어야 했어요.\n잠이 안 와요. 커피를 마시면 안 됐어요." to
                        "I can't fall asleep. I shouldn't have drunk coffee."
            )
        )

        Spacer(modifier = Modifier.height(16.dp))
    }
}