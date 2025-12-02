package com.example.pasteleriamilsabores.ui.screen

import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Cloud
import androidx.compose.material.icons.filled.Save
import androidx.compose.material.icons.filled.Storage
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.pasteleriamilsabores.viewmodel.ProductManagerViewModel
import kotlinx.coroutines.launch

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ApiProductsScreen(
    viewModel: ProductManagerViewModel,
    onBack: () -> Unit,
    onNavigateToList: () -> Unit
) {
    val snackbarHostState = remember { SnackbarHostState() }
    val scope = rememberCoroutineScope()

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Productos API") },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.Filled.ArrowBack, contentDescription = "Volver")
                    }
                }
            )
        },
        snackbarHost = { SnackbarHost(snackbarHostState) }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(24.dp),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {

            // Fila superior: Botón grande para Cargar desde API y botón Almacenar BD Local al lado
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                ElevatedButton(
                    onClick = {
                        scope.launch {
                            // Validación de conexión
                            if (viewModel.isOnline()) {
                                // Cargar desde API y luego navegar a la lista sólo si hubo datos
                                val success = viewModel.loadFromApiReturnResult()
                                if (success) {
                                    onNavigateToList()
                                } else {
                                    snackbarHostState.showSnackbar("Error al cargar desde API")
                                }
                            } else {
                                snackbarHostState.showSnackbar("Sin conexión a Internet")
                            }
                        }
                    },
                    modifier = Modifier
                        .weight(1f)
                        .height(64.dp)
                ) {
                    Icon(Icons.Default.Cloud, contentDescription = "Cargar API")
                    Spacer(modifier = Modifier.width(8.dp))
                    Text("Cargar desde API")
                }

                OutlinedButton(
                    onClick = {
                        // Almacenar en BD local: guarda los productos que actualmente estén en memoria del viewmodel
                        scope.launch {
                            val saved = viewModel.saveToDatabaseReturnResult()
                            if (saved) snackbarHostState.showSnackbar("Guardado en BD local")
                            else snackbarHostState.showSnackbar("No hay datos para guardar")
                        }
                    },
                    modifier = Modifier
                        .width(150.dp)
                        .height(64.dp)
                ) {
                    Icon(Icons.Default.Save, contentDescription = "Almacenar")
                    Spacer(modifier = Modifier.width(8.dp))
                    Text("Almacenar BD Local")
                }
            }

            Spacer(modifier = Modifier.height(24.dp))

            // Botón grande para Cargar desde BD Local (centro)
            Button(
                onClick = {
                    scope.launch {
                        val result = viewModel.loadFromDatabaseReturnResult()
                        if (result) {
                            onNavigateToList()
                        } else {
                            snackbarHostState.showSnackbar("No hay datos locales almacenados")
                        }
                    }
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(64.dp)
            ) {
                Icon(Icons.Default.Storage, contentDescription = "Cargar BD")
                Spacer(modifier = Modifier.width(8.dp))
                Text("Cargar desde Base de Datos Local")
            }
        }
    }
}
