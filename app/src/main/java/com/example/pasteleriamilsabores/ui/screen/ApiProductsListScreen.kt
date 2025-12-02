package com.example.pasteleriamilsabores.ui.screen

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.pasteleriamilsabores.data.model.ApiProduct
import com.example.pasteleriamilsabores.ui.components.ApiProductItem
import com.example.pasteleriamilsabores.viewmodel.ProductManagerState
import com.example.pasteleriamilsabores.viewmodel.ProductManagerViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ApiProductsListScreen(
    viewModel: ProductManagerViewModel,
    onBack: () -> Unit
) {
    val uiState by viewModel.uiState.collectAsState()
    val products by viewModel.currentProducts.collectAsState()

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Listado de Productos API") },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.Filled.ArrowBack, contentDescription = "Volver")
                    }
                }
            )
        }
    ) { padding ->
        when (uiState) {
            is ProductManagerState.Loading -> {
                Box(modifier = Modifier
                    .fillMaxSize()
                    .padding(padding), contentAlignment = Alignment.Center) {
                    CircularProgressIndicator()
                }
            }
            is ProductManagerState.Success -> {
                LazyColumn(modifier = Modifier
                    .fillMaxSize()
                    .padding(padding)) {
                    items(products) { p: ApiProduct ->
                        ApiProductItem(p)
                    }
                }
            }
            is ProductManagerState.Error -> {
                Box(modifier = Modifier
                    .fillMaxSize()
                    .padding(padding), contentAlignment = Alignment.Center) {
                    Text((uiState as ProductManagerState.Error).message)
                }
            }
            is ProductManagerState.Empty -> {
                Box(modifier = Modifier
                    .fillMaxSize()
                    .padding(padding), contentAlignment = Alignment.Center) {
                    Text("No hay productos para mostrar")
                }
            }
        }
    }
}
