package com.example.myfirstapp.words

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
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
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.myfirstapp.ui.theme.MyBackground

@Composable
fun SchoolScreen(navController: NavController) {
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
            text = "School & Education",
            modifier = Modifier.fillMaxWidth(),
            style = MaterialTheme.typography.headlineMedium,
            fontWeight = FontWeight.Bold,
            textAlign = TextAlign.Center
        )

        Button(
            modifier = Modifier.fillMaxWidth(), onClick = {navController.navigate("school/School & Education")}
        ) { Text(text = "School & Education", fontSize = 20.sp)}

        Button(
            modifier = Modifier.fillMaxWidth(), onClick = {navController.navigate("school/School Objects")}
        ) { Text(text = "School Objects", fontSize = 20.sp)}

        Button(
            modifier = Modifier.fillMaxWidth(), onClick = {navController.navigate("school/School Subjects")}
        ) { Text(text = "School Subjects", fontSize = 20.sp)}

        Button(
            modifier = Modifier.fillMaxWidth(), onClick = {navController.navigate("school/Technology & Science")}
        ) { Text(text = "Technology & Science", fontSize = 20.sp)}

        Button(
            modifier = Modifier.fillMaxWidth(), onClick = {navController.navigate("school/Art, Culture & Entertainment")}
        ) { Text(text = "Art, Culture & Entertainment", fontSize = 20.sp)}

        Spacer(modifier = Modifier.height(16.dp))
    }
}