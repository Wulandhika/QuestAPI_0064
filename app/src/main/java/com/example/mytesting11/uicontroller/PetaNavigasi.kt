package com.example.mytesting11.uicontroller

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.mytesting11.uicontroller.route.DestinasiHome
import com.example.mytesting11.uicontroller.route.DestinasiEntry
import com.example.mytesting11.uicontroller.route.DestinasiDetail
import com.example.mytesting11.uicontroller.route.DestinasiEdit
import com.example.mytesting11.view.HomeScreen
import com.example.mytesting11.view.EntrySiswaScreen
import com.example.mytesting11.view.DetailSiswaScreen
import com.example.mytesting11.view.EditSiswaScreen

@Composable
fun DataSiswaApp(
    navController: NavHostController = rememberNavController(),
    modifier: Modifier = Modifier
) {

    HostNavigasi(
        navController = navController,
        modifier = modifier
    )
}

@Composable
fun HostNavigasi(
    navController: NavHostController,
    modifier: Modifier = Modifier
) {

    NavHost(
        navController = navController,
        startDestination = DestinasiHome.route,
        modifier = modifier
    ) {

        // Halaman Home
        composable(DestinasiHome.route) {

            HomeScreen(

                navigateToItemEntry = {
                    navController.navigate(
                        DestinasiEntry.route
                    )
                },

                navigateToItemDetail = { id ->
                    navController.navigate(
                        "${DestinasiDetail.route}/$id"
                    )
                }
            )
        }

        // Halaman Tambah Siswa
        composable(DestinasiEntry.route) {

            EntrySiswaScreen(
                navigateBack = {
                    navController.navigate(
                        DestinasiHome.route
                    ) {
                        popUpTo(DestinasiHome.route) {
                            inclusive = true
                        }
                    }
                }
            )
        }

        // Halaman Detail Siswa
        composable(
            route = DestinasiDetail.routeWithArgs,

            arguments = listOf(
                navArgument(DestinasiDetail.itemIdArg) {
                    type = NavType.IntType
                }
            )

        ) {

            DetailSiswaScreen(

                navigateToEditItem = { id ->
                    navController.navigate(
                        "${DestinasiEdit.route}/$id"
                    )
                },

                navigateBack = {
                    navController.popBackStack()
                },

                navigateToHome = {
                    navController.navigate(
                        DestinasiHome.route
                    ) {
                        popUpTo(DestinasiHome.route) {
                            inclusive = true
                        }
                    }
                }
            )
        }

        // Halaman Edit Siswa
        composable(
            route = DestinasiEdit.routeWithArgs,

            arguments = listOf(
                navArgument(DestinasiEdit.itemIdArg) {
                    type = NavType.IntType
                }
            )

        ) {

            EditSiswaScreen(

                navigateBack = {
                    navController.popBackStack()
                },

                onNavigateUp = {
                    navController.navigateUp()
                }
            )
        }
    }
}