package com.example.managementstokobat_194.view.uicontroller

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import com.example.managementstokobat_194.R
import com.example.managementstokobat_194.view.route.kategori.DestinasiKategoriHome
import com.example.managementstokobat_194.view.route.obat.DestinasiObatHome
import com.example.managementstokobat_194.view.route.transaksi.DestinasiTransaksiEntry
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.dimensionResource
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.managementstokobat_194.view.route.transaksi.DestinasiTransaksiRiwayat
import com.example.managementstokobat_194.viewmodel.home.HomeViewModel
import com.example.managementstokobat_194.viewmodel.provider.PenyediaViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(
    navController: NavHostController,
    modifier: Modifier = Modifier,
    viewModel: HomeViewModel = viewModel(factory = PenyediaViewModel.Factory)
) {
    val namaUser = viewModel.namaUser

    Scaffold(
        topBar = {
            Column {
                TopAppBar(
                    title = {
                        Column {
                            Text(
                                text = stringResource(R.string.dashboard),
                                fontWeight = FontWeight.Bold,
                                color = colorResource(R.color.white)
                            )
                            Text(
                                text = "Hi, $namaUser",
                                style = MaterialTheme.typography.bodySmall,
                                color = colorResource(R.color.white).copy(alpha = 0.8f)
                            )
                        }
                    },
                    actions = {
                        Button(
                            onClick = {
                                navController.navigate("login") {
                                    popUpTo("home") { inclusive = true }
                                }
                            },
                            colors = ButtonDefaults.buttonColors(
                                containerColor = colorResource(R.color.error)
                            ),
                            shape = RoundedCornerShape(8.dp),
                            contentPadding = PaddingValues(
                                horizontal = 12.dp,
                                vertical = 4.dp
                            )
                        ) {
                            Text(
                                text = stringResource(R.string.logout),
                                color = Color.White,
                                style = MaterialTheme.typography.labelMedium
                            )
                        }
                    },
                    colors = TopAppBarDefaults.topAppBarColors(
                        containerColor = colorResource(R.color.teal_primary),
                        scrolledContainerColor = colorResource(R.color.teal_primary)
                    )
                )
            }
        }

    ) { padding ->

        Column(
            modifier = modifier
                .padding(padding)
                .padding(dimensionResource(R.dimen.margin_large))
                .fillMaxSize()
        ) {

            Text(
                text = stringResource(R.string.menu),
                modifier = Modifier.fillMaxWidth(),
                textAlign = TextAlign.Center,
                style = MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.Bold,
                color = colorResource(R.color.teal_dark)
            )

            Spacer(modifier = Modifier.height(dimensionResource(R.dimen.margin_large)))

            Column {

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(
                        dimensionResource(R.dimen.margin_medium)
                    )
                ) {
                    MenuCard(
                        title = stringResource(R.string.menu_obat),
                        icon = Icons.Default.MedicalServices,
                        onClick = { navController.navigate(DestinasiObatHome.route) },
                        modifier = Modifier.weight(1f)
                    )

                    MenuCard(
                        title = stringResource(R.string.menu_kategori),
                        icon = Icons.Default.Category,
                        onClick = { navController.navigate(DestinasiKategoriHome.route) },
                        modifier = Modifier.weight(1f)
                    )
                }

                Spacer(modifier = Modifier.height(dimensionResource(R.dimen.margin_medium)))

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(
                        dimensionResource(R.dimen.margin_medium)
                    )
                ) {
                    MenuCard(
                        title = stringResource(R.string.menu_transaksi),
                        icon = Icons.Default.SyncAlt,
                        onClick = { navController.navigate(DestinasiTransaksiEntry.route) },
                        modifier = Modifier.weight(1f)
                    )

                    MenuCard(
                        title = stringResource(R.string.menu_riwayat),
                        icon = Icons.Default.History,
                        onClick = {
                            navController.navigate(
                                DestinasiTransaksiRiwayat.route
                            )
                        },
                        modifier = Modifier.weight(1f)
                    )

                }
            }
        }
    }
}

@Composable
fun MenuCard(
    title: String,
    icon: ImageVector,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Card(
        onClick = onClick,
        modifier = modifier
            .height(130.dp),
        shape = RoundedCornerShape(20.dp),
        elevation = CardDefaults.cardElevation(
            defaultElevation = 6.dp,
            pressedElevation = 10.dp
        ),
        colors = CardDefaults.cardColors(
            containerColor = colorResource(R.color.teal_light)
        ),
        border = BorderStroke(
            1.dp,
            colorResource(R.color.teal_primary)
                .copy(alpha = 0.25f)
        )
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(dimensionResource(R.dimen.padding_medium)),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {

            Icon(
                imageVector = icon,
                contentDescription = title,
                tint = colorResource(R.color.teal_dark),
                modifier = Modifier.size(34.dp)
            )

            Spacer(modifier = Modifier.height(10.dp))

            Divider(
                thickness = 1.dp,
                color = colorResource(R.color.teal_primary)
                    .copy(alpha = 0.5f)
            )

            Spacer(modifier = Modifier.height(10.dp))

            Text(
                text = title,
                fontWeight = FontWeight.Bold,
                color = colorResource(R.color.teal_dark),
                textAlign = TextAlign.Center
            )
        }
    }
}

