package com.example.myfirstapp.wordstest

import android.util.Log
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.focus.FocusRequester
import androidx.compose.ui.focus.focusRequester
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.example.myfirstapp.ui.theme.MyBackground
import kotlinx.coroutines.launch

@Composable
fun WordsTest() {
    val texts = remember { mutableStateListOf<Items>() }
    val context = LocalContext.current

    val listState = rememberLazyListState()

    val focusRequesters = remember(texts.size) { List(texts.size) { FocusRequester() } }
    val focusManager = LocalFocusManager.current
    val scope = rememberCoroutineScope()

    LaunchedEffect(Unit) {
        texts.addAll(getWordsTest(context))
    }

    LazyColumn(
        state = listState,
        modifier = Modifier
            .fillMaxSize()
            .background(MyBackground)
            .imePadding()
            .padding(10.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        item {
            Spacer(modifier = Modifier.height(24.dp))

            Text(
                text = "Test Words",
                modifier = Modifier.fillMaxWidth(),
                style = MaterialTheme.typography.headlineMedium,
                fontWeight = FontWeight.Bold,
                textAlign = TextAlign.Center
            )

            Spacer(modifier = Modifier.height(24.dp))
        }

        itemsIndexed(texts) { index, item ->
            TextField(
                value = item.textfield,
                onValueChange = { newValue -> texts[index] = item.copy(textfield = newValue) },
                label = { Text(item.english) },
                singleLine = true,
                keyboardOptions = KeyboardOptions(
                    imeAction = if (index == texts.lastIndex) {
                        ImeAction.Done
                    } else {
                        ImeAction.Next
                    }
                ),
                keyboardActions = KeyboardActions(
                    onNext = {
                        val nextIndex = index + 1

                        if (nextIndex < texts.size) {
                            scope.launch {
                                listState.animateScrollToItem(nextIndex + 1, scrollOffset = -700)
                                focusRequesters[nextIndex].requestFocus()
                            }
                        }
                    },
                    onDone = {
                        focusManager.clearFocus()
                    }
                ),
                modifier = Modifier.fillMaxWidth().focusRequester(focusRequesters[index])
            )
            Spacer(modifier = Modifier.height(24.dp))
        }

        item {
            Spacer(modifier = Modifier.height(24.dp))

            Button(
                onClick = { checkAnswers(texts) },
                enabled = texts.all { !it.textfield.isEmpty() }
            ) { Text(text = "Check answers") }

            Spacer(modifier = Modifier.height(24.dp))
        }
    }
}

fun checkAnswers(items : List<Items>) {
    items.forEach { item ->
        var result = "correct"
        if(item.korean.compareTo(item.textfield) != 0) result = "false"
        Log.d("WordsTest", result)
    }

}