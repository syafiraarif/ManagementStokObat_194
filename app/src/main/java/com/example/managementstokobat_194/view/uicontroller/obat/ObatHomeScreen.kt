package com.example.managementstokobat_194.view.uicontroller.obat

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.MedicalServices
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.input.nestedscroll.nestedScroll
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.dimensionResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import com.example.managementstokobat_194.R
import com.example.managementstokobat_194.modeldata.DataObat
import com.example.managementstokobat_194.viewmodel.obat.ObatHomeViewModel
import com.example.managementstokobat_194.viewmodel.obat.StatusUiObat
import com.example.managementstokobat_194.viewmodel.provider.PenyediaViewModel
import com.example.managementstokobat_194.view.route.obat.DestinasiObatHome
import com.example.managementstokobat_194.view.uicontroller.AppTopBar

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HalamanHomeObat(
    navController: NavHostController,
    navigateToObatEntry: () -> Unit,
    navigateToObatDetail: (Int) -> Unit,
    modifier: Modifier = Modifier,
    viewModel: ObatHomeViewModel = viewModel(factory = PenyediaViewModel.Factory)
) {

    val refresh =
        navController.currentBackStackEntry
            ?.savedStateHandle
            ?.getStateFlow("refreshObat", false)
            ?.collectAsState()

    LaunchedEffect(refresh?.value) {
        if (refresh?.value == true) {
            viewModel.loadObat()
            navController.currentBackStackEntry
                ?.savedStateHandle
                ?.set("refreshObat", false)
        }
    }
    val scrollBehavior = TopAppBarDefaults.pinnedScrollBehavior()

    Scaffold(
        modifier = modifier
            .nestedScroll(scrollBehavior.nestedScrollConnection)
            .fillMaxSize(),
        topBar = {
            AppTopBar(
                title = DestinasiObatHome.titleRes,
                canNavigateBack = true,
                navigateUp = { navController.popBackStack() },
                scrollBehavior = scrollBehavior
            )
        },
        floatingActionButton = {
            FloatingActionButton(
                onClick = navigateToObatEntry,
                containerColor = colorResource(R.color.teal_primary),
                contentColor = colorResource(R.color.white)
            ) {
                Icon(Icons.Default.Add, contentDescription = null)
            }
        }
    ) { innerPadding ->
        HomeObatBody(
            statusUiObat = viewModel.listObat,
            viewModel = viewModel,
            onDetailClick = navigateToObatDetail,
            retryAction = viewModel::loadObat,
            modifier = Modifier
                .padding(innerPadding)
                .fillMaxSize()
        )
    }
}


@Composable
fun HomeObatBody(
    statusUiObat: StatusUiObat,
    viewModel: ObatHomeViewModel,
    onDetailClick: (Int) -> Unit,
    retryAction: () -> Unit,
    modifier: Modifier = Modifier
) {

    var keyword by remember { mutableStateOf("") }

    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = modifier.padding(dimensionResource(R.dimen.padding_medium))
    ) {

        SearchObatField(
            value = keyword,
            onValueChange = {
                keyword = it
                if (it.isNotBlank()) {
                    viewModel.searchObat(it)
                } else {
                    viewModel.loadObat()
                }
            }
        )

        Spacer(modifier = Modifier.height(16.dp))

        when (statusUiObat) {
            is StatusUiObat.Loading -> LoadingObatScreen()

            is StatusUiObat.Success ->
                DaftarObat(
                    itemObat = statusUiObat.obat,
                    onDetailClick = onDetailClick
                )
            is StatusUiObat.Error ->
                ErrorObatScreen(
                    retryAction = retryAction,
                    modifier = modifier.fillMaxSize()
                )
        }
    }
}


@Composable
fun LoadingObatScreen(
    modifier: Modifier = Modifier
) {
    Image(
        modifier = modifier.size(200.dp),
        painter = painterResource(R.drawable.loading_img),
        contentDescription = stringResource(R.string.loading)
    )
}

@Composable
fun ErrorObatScreen(
    retryAction: () -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier,
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = stringResource(R.string.gagal),
            modifier = Modifier.padding(16.dp),
            color = colorResource(R.color.error)
        )
        Button(
            onClick = retryAction,
            colors = ButtonDefaults.buttonColors(
                containerColor = colorResource(R.color.teal_primary)
            )
        ) {
            Text(stringResource(R.string.retry))
        }
    }
}

@Composable
fun SearchObatField(
    value: String,
    onValueChange: (String) -> Unit
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(14.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 6.dp),
        colors = CardDefaults.cardColors(
            containerColor = colorResource(R.color.white)
        )
    ) {
        TextField(
            value = value,
            onValueChange = onValueChange,
            placeholder = { Text("Cari nama obat") },
            singleLine = true,
            colors = TextFieldDefaults.colors(
                focusedContainerColor = colorResource(R.color.white),
                unfocusedContainerColor = colorResource(R.color.white),
                focusedIndicatorColor = Color.Transparent,
                unfocusedIndicatorColor = Color.Transparent
            ),
            modifier = Modifier.fillMaxWidth()
        )
    }
}

@Composable
fun DaftarObat(
    itemObat: List<DataObat>,
    onDetailClick: (Int) -> Unit
) {
    LazyColumn(
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        items(itemObat, key = { it.obat_id }) { obat ->
            ItemObat(
                obat = obat,
                onDetailClick = onDetailClick
            )
        }
    }
}

@Composable
fun ItemObat(
    obat: DataObat,
    onDetailClick: (Int) -> Unit,
    modifier: Modifier = Modifier
) {
    val accentColor = colorResource(R.color.teal_primary)

    Card(
        modifier = modifier
            .fillMaxWidth()
            .clickable { onDetailClick(obat.obat_id) },
        shape = RoundedCornerShape(16.dp),
        elevation = CardDefaults.cardElevation(
            defaultElevation = 3.dp,
            pressedElevation = 6.dp
        ),
        colors = CardDefaults.cardColors(
            containerColor = colorResource(R.color.white)
        )
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(14.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {

            Box(
                modifier = Modifier
                    .width(5.dp)
                    .height(56.dp)
                    .background(
                        accentColor,
                        RoundedCornerShape(10.dp)
                    )
            )

            Spacer(modifier = Modifier.width(12.dp))

            Box(
                modifier = Modifier
                    .size(44.dp)
                    .background(
                        accentColor.copy(alpha = 0.15f),
                        RoundedCornerShape(12.dp)
                    ),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = Icons.Default.MedicalServices,
                    contentDescription = null,
                    tint = accentColor
                )
            }

            Spacer(modifier = Modifier.width(12.dp))

            Column(
                modifier = Modifier.weight(1f)
            ) {
                Text(
                    text = obat.nama_obat,
                    style = MaterialTheme.typography.titleMedium,
                    color = accentColor
                )

                Spacer(modifier = Modifier.height(4.dp))

                Text(
                    text = obat.nama_kategori ?: "Tanpa kategori",
                    style = MaterialTheme.typography.bodySmall,
                    color = colorResource(R.color.text_secondary)
                )
            }

            Text(
                text = obat.stok.toString(),
                style = MaterialTheme.typography.titleLarge,
                color = accentColor
            )
        }
    }
}


