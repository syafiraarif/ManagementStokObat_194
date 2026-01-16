package com.example.managementstokobat_194.view.uicontroller.obat

import android.os.Build
import androidx.annotation.RequiresApi
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Scaffold
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Modifier
import androidx.compose.ui.input.nestedscroll.nestedScroll
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import com.example.managementstokobat_194.viewmodel.obat.ObatEditViewModel
import com.example.managementstokobat_194.viewmodel.provider.PenyediaViewModel
import com.example.managementstokobat_194.view.route.obat.DestinasiObatEdit
import com.example.managementstokobat_194.view.uicontroller.AppTopBar
import kotlinx.coroutines.launch

@RequiresApi(Build.VERSION_CODES.O)
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ObatEditScreen(
    navController: NavHostController,
    navigateBack: () -> Unit,
    navigateUp: () -> Unit,
    modifier: Modifier = Modifier,
    viewModel: ObatEditViewModel = viewModel(factory = PenyediaViewModel.Factory)
) {
    val coroutineScope = rememberCoroutineScope()
    val scrollBehavior = TopAppBarDefaults.enterAlwaysScrollBehavior()

    Scaffold(
        modifier = modifier.nestedScroll(scrollBehavior.nestedScrollConnection),
        topBar = {
            AppTopBar(
                title = DestinasiObatEdit.titleRes,
                canNavigateBack = true,
                navigateUp = navigateUp,
                scrollBehavior = scrollBehavior
            )
        }
    ) { innerPadding ->
        EntryObatBody(
            uiStateObat = viewModel.uiStateObat,
            listKategori = viewModel.listKategori,
            errorMessage = viewModel.errorMessage,
            onValueChange = viewModel::updateUiState,
            onSaveClick = {
                coroutineScope.launch {
                    val success = viewModel.editObat()
                    if (success) {
                        navController.previousBackStackEntry
                            ?.savedStateHandle
                            ?.set("refreshObat", true)

                        navigateBack()
                    }
                }
            },
            isEdit = true,
            modifier = Modifier.padding(innerPadding)
        )
    }
}
