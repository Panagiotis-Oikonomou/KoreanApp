package com.example.myfirstapp.words

import androidx.navigation.NavGraphBuilder
import androidx.navigation.NavHostController
import androidx.navigation.compose.composable
import com.example.myfirstapp.layouts.WordsLayout
import com.example.myfirstapp.words.screens.AdjectivesScreen
import com.example.myfirstapp.words.screens.BodyScreen
import com.example.myfirstapp.words.screens.DirectionsScreen
import com.example.myfirstapp.words.screens.EmotionsScreen
import com.example.myfirstapp.words.screens.FoodsScreen
import com.example.myfirstapp.words.screens.GeographyScreen
import com.example.myfirstapp.words.screens.ObjectsScreen
import com.example.myfirstapp.words.screens.SchoolScreen
import com.example.myfirstapp.words.screens.SocietyScreen
import com.example.myfirstapp.words.screens.VerbsScreen
import com.example.myfirstapp.words.screens.WorkScreen

fun NavGraphBuilder.wordsGraph(
    navController: NavHostController
) {
    composable("words") { WordsScreen(navController) }
    composable("adjectives") { AdjectivesScreen(navController) }
    composable("verbs") { VerbsScreen(navController) }
    composable("geography") { GeographyScreen(navController) }
    composable("objects") { ObjectsScreen(navController) }
    composable("school") { SchoolScreen(navController) }
    composable("body") { BodyScreen(navController) }
    composable("directions") { DirectionsScreen(navController) }
    composable("emotions") { EmotionsScreen(navController) }
    composable("foods") { FoodsScreen(navController) }
    composable("society") { SocietyScreen(navController) }
    composable("work") { WorkScreen(navController) }

    composable("{upperLevel}/{categoryName}") { backStackEntry ->
        val categoryName = backStackEntry.arguments
            ?.getString("categoryName") ?: ""

        val whatFile = backStackEntry.arguments
            ?.getString("upperLevel") ?: ""
        var file = "$whatFile.txt"

        WordsLayout(categoryName, file)
    }
}