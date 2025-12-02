package com.example.pasteleriamilsabores.ui.components

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.pasteleriamilsabores.data.model.ApiProduct

@Composable
fun ApiProductItem(p: ApiProduct) {
    Card(modifier = Modifier
        .fillMaxWidth()
        .padding(vertical = 8.dp),
        shape = RoundedCornerShape(8.dp)
    ) {
        Column(modifier = Modifier.padding(12.dp)) {
            Text(text = p.nombre, style = MaterialTheme.typography.titleMedium)
            Text(text = p.categoria, style = MaterialTheme.typography.bodyMedium)
            Text(text = p.descripcion, style = MaterialTheme.typography.bodySmall)
            Text(text = "Precio: $${p.precio}", style = MaterialTheme.typography.bodyMedium)
        }
    }
}

