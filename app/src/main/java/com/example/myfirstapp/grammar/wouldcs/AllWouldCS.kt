package com.example.myfirstapp.grammar.wouldcs

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Text
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.Alignment
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.myfirstapp.ui.theme.MyBackground

@Composable
fun AllWouldCS(navController: NavController) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MyBackground)
            .verticalScroll(rememberScrollState())
            .padding(10.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Spacer(modifier = Modifier.height(24.dp))

        Text(
            text = "Would, Could, Should",
            modifier = Modifier.fillMaxWidth(),
            style = MaterialTheme.typography.headlineMedium,
            fontWeight = FontWeight.Bold,
            textAlign = TextAlign.Center
        )

        Button(
            modifier = Modifier.fillMaxWidth(), onClick = {navController.navigate("cando")}
        ) { Text("ㄹ/을 수 있다/없다 — Ability, Possibility, Permission")}

        Button(
            modifier = Modifier.fillMaxWidth(), onClick = {navController.navigate("shouldhave")}
        ) { Text("-아/어 야겠다/야되겠다, -아/어 + 야 되다/하다 — I Should Verb and I Have to Verb")}

        Button(
            modifier = Modifier.fillMaxWidth(), onClick = {navController.navigate("wouldve")}
        ) { Text("-았/었을 것이다 — Would've")}

        Button(
            modifier = Modifier.fillMaxWidth(), onClick = {navController.navigate("couldve")}
        ) { Text("-ㄹ/을 수 있었을 것이다 — Could've")}

        Button(
            modifier = Modifier.fillMaxWidth(), onClick = {navController.navigate("shouldveone")}
        ) { Text("-았/었어야 했다(됐다) — Should've")}

        Button(
            modifier = Modifier.fillMaxWidth(), onClick = {navController.navigate("shouldvetwo")}
        ) { Text("-ㄹ/을 걸 그랬다 — Should've")}

        Button(
            modifier = Modifier.fillMaxWidth(), onClick = {navController.navigate("shouldvethree")}
        ) { Text("-지 그랬다 — Should've")}

        Button(
            modifier = Modifier.fillMaxWidth(), onClick = {navController.navigate("regret")}
        ) { Text("괜히 — Showing Regret")}

        Spacer(modifier = Modifier.height(16.dp))
    }
}