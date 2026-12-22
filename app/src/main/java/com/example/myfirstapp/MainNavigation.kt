package com.example.myfirstapp

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.myfirstapp.grammar.grammarGraph
import com.example.myfirstapp.words.wordsGraph
import com.example.myfirstapp.wordstest.WordsTest

@Composable
fun MainNavigation() {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = "home"
    ) {
        composable("home") {
            HomeScreen(navController)
        }
        composable("wordstest") {
            WordsTest()
        }

        grammarGraph(navController)
        wordsGraph(navController)
    }
}