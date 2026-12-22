package com.example.myfirstapp.wordstest

import android.util.Log
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.example.myfirstapp.ui.theme.MyBackground

@Composable
fun WordsTest() {
    val texts = remember { mutableStateListOf<Items>() }

    LaunchedEffect(Unit) {
        texts.addAll(getWordsTest())
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MyBackground)
            .verticalScroll(rememberScrollState())
            .padding(10.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(16.dp),
    ) {
        Spacer(modifier = Modifier.height(24.dp))

        Text(
            text = "Test Words",
            modifier = Modifier.fillMaxWidth(),
            style = MaterialTheme.typography.headlineMedium,
            fontWeight = FontWeight.Bold,
            textAlign = TextAlign.Center
        )

        Spacer(modifier = Modifier.height(24.dp))

        texts.forEachIndexed { index, item ->
            Text(text = item.english)
            Text(text = item.textfield)
            TextField(value = item.textfield, onValueChange = { newValue -> texts[index] = item.copy(textfield = newValue) })
        }

        Spacer(modifier = Modifier.height(24.dp))

        Button(
            onClick = { Log.d("WordsTest", "test") },
            enabled = texts.all { !it.textfield.isEmpty() }
        ) { Text(text = "Check answers") }

        Spacer(modifier = Modifier.height(24.dp))
    }
}