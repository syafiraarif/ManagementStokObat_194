package com.example.managementstokobat_194.view.uicontroller

import android.os.Build
import androidx.annotation.RequiresApi
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavType
import androidx.navigation.compose.*
import androidx.navigation.navArgument
import com.example.managementstokobat_194.view.route.*
import com.example.managementstokobat_194.view.route.kategori.*
import com.example.managementstokobat_194.view.route.obat.*
import com.example.managementstokobat_194.view.route.transaksi.*
import com.example.managementstokobat_194.view.uicontroller.kategori.*
import com.example.managementstokobat_194.view.uicontroller.obat.*
import com.example.managementstokobat_194.view.uicontroller.transaksi.*

@RequiresApi(Build.VERSION_CODES.O)
@Composable
fun StokObatApp(modifier: Modifier = Modifier) {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = DestinasiLogin.route
    ) {

        composable(DestinasiLogin.route) {
            LoginScreen(navController)
        }

        composable(DestinasiRegister.route) {
            RegisterScreen(navController)
        }

        composable(DestinasiHome.route) {
            HomeScreen(navController)
        }

        composable(DestinasiObatHome.route) {
            HalamanHomeObat(
                navController = navController,
                navigateToObatEntry = {
                    navController.navigate(DestinasiObatEntry.route)
                },
                navigateToObatDetail = { id ->
                    navController.navigate("${DestinasiObatDetail.route}/$id")
                }
            )
        }

        composable(DestinasiObatEntry.route) {
            HalamanEntryObat(
                navController = navController,
                navigateBack = { navController.popBackStack() }
            )
        }

        composable(
            route = DestinasiObatDetail.routeWithArg,
            arguments = listOf(
                navArgument(DestinasiObatDetail.itemIdArg) {
                    type = NavType.IntType
                }
            )
        ) {
            ObatDetailScreen(
                navController = navController,
                navigateToEdit = { id ->
                    navController.navigate("obat_edit/$id")
                },
                navigateBack = {
                    navController.popBackStack()
                }
            )
        }

        composable(
            route = "${DestinasiObatEdit.route}/{idObat}",
            arguments = listOf(
                navArgument("idObat") { type = NavType.IntType }
            )
        ) {
            ObatEditScreen(
                navController = navController,
                navigateBack = { navController.popBackStack() },
                navigateUp = { navController.navigateUp() }
            )
        }

        composable(route = DestinasiKategoriHome.route) {
            HalamanHomeKategori(
                navController = navController,
                navigateToKategoriEntry = {
                    navController.navigate(DestinasiKategoriEntry.route)
                },
                navigateBack = { navController.popBackStack() }
            )
        }

        composable(route = DestinasiKategoriEntry.route) {
            HalamanEntryKategori(
                navController = navController,
                navigateBack = { navController.popBackStack() }
            )
        }

        composable(
            route = DestinasiKategoriEdit.routeWithArg,
            arguments = listOf(
                navArgument(DestinasiKategoriEdit.ID_KATEGORI) {
                    type = NavType.IntType
                }
            )
        ) {
            KategoriEditScreen(
                navigateBack = {
                    navController.previousBackStackEntry
                        ?.savedStateHandle
                        ?.set("refreshKategori", true)
                    navController.popBackStack()
                },
                navigateUp = { navController.navigateUp() }
            )
        }

        composable(DestinasiTransaksiEntry.route) {
            HalamanEntryTransaksi(
                navigateBack = { navController.popBackStack() },
                navController = navController,
            )
        }

        composable(DestinasiTransaksiRiwayat.route) {
            HalamanHomeTransaksi(
                navigateToEntryTransaksi = {
                    navController.navigate(DestinasiTransaksiEntry.route)
                },

                navigateToEditTransaksi = { transaksi ->
                    navController.navigate(
                        "${DestinasiTransaksiEdit.route}/${transaksi.transaksi_id}"
                    )
                },
                navigateBack = {
                    navController.popBackStack()
                },
                navController = navController,

                )
        }

        composable(
            route = DestinasiTransaksiEdit.routeWithArg,
            arguments = listOf(
                navArgument(DestinasiTransaksiEdit.ID_TRANSAKSI) {
                    type = NavType.IntType
                }
            )
        ) { backStackEntry ->

            val idTransaksi =
                backStackEntry.arguments
                    ?.getInt(DestinasiTransaksiEdit.ID_TRANSAKSI)
                    ?: return@composable

            EditTransaksiScreen(
                navigateBack = { navController.popBackStack() },
                idTransaksi = idTransaksi
            )
        }

    }
}
