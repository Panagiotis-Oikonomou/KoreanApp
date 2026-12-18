package com.example.myfirstapp.grammar.wouldcs

import androidx.navigation.NavGraphBuilder
import androidx.navigation.NavHostController
import androidx.navigation.compose.composable

fun NavGraphBuilder.wouldcsGraph(
    navController: NavHostController
) {
    composable("wouldcouldshould") { AllWouldCS(navController) }

    composable("cando") { CanDo() }
    composable("shouldhave") { ShouldHave() }
    composable("wouldve") { WouldVe() }
    composable("couldve") { CouldVe() }
    composable("shouldveone") { ShouldVeOne() }
    composable("shouldvetwo") { ShouldVeTwo() }
    composable("shouldvethree") { ShouldVeThree() }
    composable("regret") { Regret() }
}