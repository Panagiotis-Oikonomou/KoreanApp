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
import com.example.myfirstapp.layouts.ExamplesLayout
import com.example.myfirstapp.layouts.StructureLayout
import com.example.myfirstapp.ui.theme.MyBackground

@Composable
fun CouldVe() {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MyBackground)
            .verticalScroll(rememberScrollState())
            .padding(10.dp)
    ) {
        Spacer(modifier = Modifier.height(34.dp))

        Text(text = "Could've", fontSize = 30.sp, fontWeight = FontWeight.Bold)

        Spacer(modifier = Modifier.height(24.dp))

        Text(
            text = "1) When refereeing to a hypothetical situation that didn't happen (same usage with \"would've\").",
            fontSize = 16.sp
        )
        Text(
            text = "Side Note: For \"Verb-았/었을 것이다. (would've)\" and \"-ㄹ/을 수 있었을 것이다 (could've)\","
                + " you can sometimes just use the past tense (without the future tense).\n",
            fontSize = 16.sp
        )

        Text(
            text = "Verb-았/었을 것이다 -> Verb-았/었어요\n"
                + " -ㄹ/을 수 있었을 것이다-> -ㄹ/을 수 있었어요\n",
            fontSize = 16.sp
        )
        Text(
            text = "This way it adds more \"certainty\", and can be likened to saying \"without a doubt,"
                + " that would've happened or could've happened.\"",
            fontSize = 16.sp
        )

        Spacer(modifier = Modifier.height(20.dp))

        Text( text = "Structure", fontSize = 20.sp, fontWeight = FontWeight.Bold)

        Spacer(modifier = Modifier.height(8.dp))

        StructureLayout(
            listOf(
                "Verb stem-ㄹ/을 수 있었을 것이다",
                "Verb stem-ㄹ/을 수 없었을 것이다",
                "Verb stem-지 못했을 것이다",
                "못 Verb + 았/었을 것이다"
            )
        )

        Spacer(modifier = Modifier.height(20.dp))

        Text(text = "Examples", fontSize = 20.sp, fontWeight = FontWeight.Bold)

        Spacer(modifier = Modifier.height(8.dp))

        ExamplesLayout(
            listOf(
                "알람을 맞췄다면 제 시간에 일어날 수 있었을 거예요." to "If I had set an alarm, I could have woken up on time.",
                "선생님이 아니었다면 해낼 수 없었을 거예요." to "Without you, I couldn't have made it.",
                "알람을 맞췄다면 제 시간에 일어날 수 있었어요." to "If I had set an alarm, I absolutely could have woken up on time."
            )
        )
        Spacer(modifier = Modifier.height(20.dp))

        Text(
            text = "2) When referring to something you could have done in the past but didn't for a reason.",
            fontSize = 16.sp
        )
        Spacer(modifier = Modifier.height(20.dp))

        Text( text = "Structure", fontSize = 20.sp, fontWeight = FontWeight.Bold)

        Spacer(modifier = Modifier.height(8.dp))

        StructureLayout(
            listOf(
                "-ㄹ/을 수 있었다",
                "-ㄹ/을 수도 있었다 - this one focuses more on the \"possibility\" and sounds less definitive."
            )
        )

        Spacer(modifier = Modifier.height(20.dp))

        Text(text = "Examples", fontSize = 20.sp, fontWeight = FontWeight.Bold)

        Spacer(modifier = Modifier.height(8.dp))

        ExamplesLayout(
            listOf(
                "살 수 있었는데  돈을 아끼려고 안 샀어요." to "I could've bought it, but didn't (to save money).",
                "전화할 수 있었는데 너무 귀찮았어요." to "I could've called you, but I was too lazy.",
                "공부할 수도 있었는데 아팠어요." to "I could've studied, but I was sick.",
                "더 빨리 출발했다면 제 시간에 도착할 수 있었을 거예요." to "If I had left faster, I could have arrived on time.",
                "일찍 일어날 수 있었는데 머리가 아파서 다시 잤어요." to "I could have waken up early but I had a headache so I went back to sleep.",
                "내 도움이 없었다면 다 하지 못했을 거예요." to "If it wasn't for your help, I couldn't have finished it."
            )

        )

        Spacer(modifier = Modifier.height(16.dp))
    }
}