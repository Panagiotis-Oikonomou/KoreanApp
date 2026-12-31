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
fun WouldVe() {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MyBackground)
            .verticalScroll(rememberScrollState())
            .padding(10.dp)
    ) {
        Spacer(modifier = Modifier.height(34.dp))

        Text(text = "Would've", fontSize = 30.sp, fontWeight = FontWeight.Bold)

        Spacer(modifier = Modifier.height(24.dp))

        Text(
            text = "If (S) had ~ + (S) would've\n"
                + "If I had know, I would have done better\n"
                + "Had I know, I would have done it differently",
            fontSize = 16.sp
        )

        Spacer(modifier = Modifier.height(20.dp))

        Text( text = "Structure", fontSize = 20.sp, fontWeight = FontWeight.Bold)

        Spacer(modifier = Modifier.height(8.dp))

        StructureLayout(listOf("Verb -았/었다면/으면/더라면 + Verb -았/었을 것이다"))

        Spacer(modifier = Modifier.height(20.dp))

        Text(text = "(으)면 vs 다면", fontSize = 20.sp, fontWeight = FontWeight.Bold)

        Spacer(modifier = Modifier.height(8.dp))

        Text(
            text = "(으)면: both for real conditions (cause and effect) and hypothetical situations.",
            fontSize = 16.sp
        )
        Text(
            text = "다면: only for hypothetical (imagined) situations.",
            fontSize = 16.sp
        )
        Spacer(modifier = Modifier.height(10.dp))

        ExamplesLayout(
            listOf(
                "다 하면 말해." to "If you are finished tell me.",
                "꾸준히 연습하면 한국어가 많이 늘 거예요." to "If you consistently practice your Korean will improve by a lot.",
                "(만약) 가족이 없으면 정말 슬플 거예요." to "If I had no family, I'll be really sad."
            )
        )


        Text(
            text = "-았/었더라면 adds more of an emotional nuance, usually regret or relief.",
            fontSize = 20.sp, fontWeight = FontWeight.Bold
        )
        Spacer(modifier = Modifier.height(10.dp))

        ExamplesLayout(
            listOf(
                "좀 더 열심히 했더라면 시험에 합격했을 거야." to "If I had worked harder, I would've pass the test.(regret)",
                "구급차가 일찍 안 왔더라면 저는 죽었을 거야." to "If the ambulance hadn't come early, I would've had died.(relief)"
            )
        )

        Spacer(modifier = Modifier.height(8.dp))

        ExamplesLayout(
            listOf(
                "네가 전화를 더 일찍 했다면 받았을 거야." to "If you had call me sooner, I would've answered.",
                "계속 훈련했더라면 금메달 땄을 거야." to "If I had continued training, I would've won a gold medal.(make it regretful)",
                "제 친구가 초대하지 않았으면 저는 오지 않았을 거예요." to "If my friend hadn't invited me, I wouldn't have come.",
                "지하철이  조금이라도 늦게 왔으면 지각했을 거예요." to "I would have been late if the train had come even just a little bit late.",
                "너를 만나지 않았더라면 행복하지 않았을 거예요." to "If i hadn't met you, I wouldn't been happy.",
                "차가 막혔으면 지금쯤 도착했을 거예요." to "If there hadn't been a traffic jam, I would have arrived by now."
            )
        )

        Spacer(modifier = Modifier.height(16.dp))
    }
}