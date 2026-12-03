package com.example.mytesting11.view

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.mytesting11.modeldata.DataSiswa
import com.example.mytesting11.uicontroller.route.DestinasiDetail
import com.example.mytesting11.viewmodel.DetailViewModel
import com.example.mytesting11.viewmodel.PenyediaViewModel
import com.example.mytesting11.viewmodel.StatusUIDetail
import kotlinx.coroutines.launch

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DetailSiswaScreen(
    navigateToEditItem: (Int) -> Unit,
    navigateBack: () -> Unit,
    navigateToHome: () -> Unit,
    modifier: Modifier = Modifier,
    viewModel: DetailViewModel = viewModel(
        factory = PenyediaViewModel.Factory
    )
) {
    val coroutineScope = rememberCoroutineScope()

    var showDeleteDialog by remember {
        mutableStateOf(false)
    }

    var isDeleting by remember {
        mutableStateOf(false)
    }

    var errorMessage by remember {
        mutableStateOf("")
    }

    LaunchedEffect(Unit) {
        viewModel.getSatuSiswa()
    }

    Scaffold(
        topBar = {
            SiswaTopAppBar(
                title = stringResource(DestinasiDetail.titleRes),
                canNavigateBack = true,
                navigateUp = navigateBack
            )
        },
        modifier = modifier
    ) { innerPadding ->

        Column(
            modifier = Modifier
                .padding(innerPadding)
                .padding(16.dp)
                .fillMaxSize()
        ) {

            when (val status = viewModel.statusUIDetail) {

                is StatusUIDetail.Loading -> {
                    LoadingScreen()
                }

                is StatusUIDetail.Error -> {
                    ErrorScreen(
                        retryAction = viewModel::getSatuSiswa,
                        modifier = Modifier.fillMaxSize()
                    )
                }

                is StatusUIDetail.Success -> {

                    DetailSiswaBody(
                        siswa = status.statusiswa,
                        onEditClick = {
                            navigateToEditItem(
                                status.statusiswa.id
                            )
                        },
                        onDeleteClick = {
                            showDeleteDialog = true
                        },
                        isDeleting = isDeleting
                    )
                }
            }

            if (errorMessage.isNotEmpty()) {
                Text(
                    text = errorMessage,
                    color = MaterialTheme.colorScheme.error,
                    modifier = Modifier.padding(top = 12.dp)
                )
            }
        }
    }

    if (showDeleteDialog) {

        AlertDialog(
            onDismissRequest = {
                showDeleteDialog = false
            },

            title = {
                Text("Hapus Data Siswa")
            },

            text = {
                Text(
                    "Apakah Anda yakin ingin menghapus data siswa ini?"
                )
            },

            confirmButton = {
                TextButton(
                    onClick = {
                        showDeleteDialog = false
                        isDeleting = true
                        errorMessage = ""

                        coroutineScope.launch {
                            try {
                                val berhasil =
                                    viewModel.hapusSatuSiswa()

                                if (berhasil) {
                                    navigateToHome()
                                } else {
                                    errorMessage =
                                        "Gagal menghapus data siswa."
                                }
                            } finally {
                                isDeleting = false
                            }
                        }
                    }
                ) {
                    Text("Hapus")
                }
            },

            dismissButton = {
                TextButton(
                    onClick = {
                        showDeleteDialog = false
                    }
                ) {
                    Text("Batal")
                }
            }
        )
    }
}

@Composable
fun DetailSiswaBody(
    siswa: DataSiswa,
    onEditClick: () -> Unit,
    onDeleteClick: () -> Unit,
    isDeleting: Boolean = false,
    modifier: Modifier = Modifier
) {

    Column(
        modifier = modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {

        Card(
            modifier = Modifier.fillMaxWidth(),
            elevation = CardDefaults.cardElevation(
                defaultElevation = 4.dp
            )
        ) {

            Column(
                modifier = Modifier.padding(16.dp),
                verticalArrangement =
                    Arrangement.spacedBy(12.dp)
            ) {

                Text(
                    text = "Detail Data Siswa",
                    style = MaterialTheme.typography.titleLarge
                )

                HorizontalDivider()

                Text(
                    text = "Nama",
                    style = MaterialTheme.typography.labelLarge
                )

                Text(
                    text = siswa.nama,
                    style = MaterialTheme.typography.bodyLarge
                )

                Text(
                    text = "Alamat",
                    style = MaterialTheme.typography.labelLarge
                )

                Text(
                    text = siswa.alamat,
                    style = MaterialTheme.typography.bodyLarge
                )

                Text(
                    text = "Nomor Telepon",
                    style = MaterialTheme.typography.labelLarge
                )

                Text(
                    text = siswa.telpon,
                    style = MaterialTheme.typography.bodyLarge
                )
            }
        }

        Button(
            onClick = onEditClick,
            enabled = !isDeleting,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Edit Data")
        }

        OutlinedButton(
            onClick = onDeleteClick,
            enabled = !isDeleting,
            modifier = Modifier.fillMaxWidth(),
            colors = ButtonDefaults.outlinedButtonColors(
                contentColor = MaterialTheme.colorScheme.error
            )
        ) {
            Text(
                if (isDeleting) "Menghapus..." else "Hapus Data"
            )
        }
    }
}