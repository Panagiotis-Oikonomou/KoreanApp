package com.example.myfirstapp.wordstest

import android.content.Context

data class Items(
    var korean: String,
    var english: String,
    var textfield: String
)

fun getWordsTest(context : Context): List<Items> {
    return getWordsToTest(context, "School & Education", "school.txt")
}

fun getWordsToTest(
    context: Context,
    category: String,
    file: String
): List<Items> {
    val result = mutableListOf<Items>()
    var readingCategory = false

    context.assets.open(file).bufferedReader().use { reader ->

        reader.forEachLine { line ->
            when {
                line.trim() == "[$category]" -> { readingCategory = true }

                line.trim() == "[End]" -> { readingCategory = false }

                readingCategory -> {
                    val parts = line.split(":", limit = 2)

                    if (parts.size == 2) {
                        result.add(Items(parts[1].trim(), parts[0].trim(), ""))
                    }
                }
            }
        }
    }

    return result
}