package com.example.managementstokobat_194.view.uicontroller.kategori

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Modifier
import androidx.compose.ui.input.nestedscroll.nestedScroll
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.managementstokobat_194.viewmodel.kategori.KategoriEditViewModel
import com.example.managementstokobat_194.viewmodel.provider.PenyediaViewModel
import com.example.managementstokobat_194.view.route.kategori.DestinasiKategoriEdit
import com.example.managementstokobat_194.view.uicontroller.AppTopBar
import kotlinx.coroutines.launch

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun KategoriEditScreen(
    navigateBack: () -> Unit,
    navigateUp: () -> Unit,
    modifier: Modifier = Modifier,
    viewModel: KategoriEditViewModel =
        viewModel(factory = PenyediaViewModel.Factory)
) {
    val coroutineScope = rememberCoroutineScope()
    val scrollBehavior = TopAppBarDefaults.enterAlwaysScrollBehavior()

    Scaffold(
        modifier = modifier.nestedScroll(scrollBehavior.nestedScrollConnection),
        topBar = {
            AppTopBar(
                title = DestinasiKategoriEdit.titleRes,
                canNavigateBack = true,
                navigateUp = navigateUp,
                scrollBehavior = scrollBehavior
            )
        }
    ) { innerPadding ->
        EntryKategoriBody(
            uiStateKategori = viewModel.uiStateKategori,
            onValueChange = viewModel::updateUiState,
            onSaveClick = {
                coroutineScope.launch {
                    viewModel.editKategori()
                    navigateBack()
                }
            },
            modifier = Modifier.padding(innerPadding)
        )
    }
}
