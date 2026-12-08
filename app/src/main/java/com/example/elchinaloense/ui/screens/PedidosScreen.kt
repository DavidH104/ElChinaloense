package com.example.elchinaloense.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.AccessTime
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Remove
import androidx.compose.material.icons.filled.ShoppingCart
import androidx.compose.material.icons.outlined.Delete
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.elchinaloense.data.local.PedidoEntity
import com.example.elchinaloense.data.local.PlatilloEntity
import com.example.elchinaloense.ui.theme.*
import com.example.elchinaloense.viewmodel.ItemCarrito
import java.util.Locale

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PedidosScreen(
    esAdmin: Boolean,
    correoUsuarioActivo: String?,
    carrito: List<ItemCarrito>,
    pedidos: List<PedidoEntity>,
    pedidoAEliminar: PedidoEntity?,
    mensaje: String?,
    onConsumirMensaje: () -> Unit,
    onAgregarUno: (PlatilloEntity) -> Unit,
    onQuitarUno: (Int) -> Unit,
    onConfirmarPedido: () -> Unit,
    onAsignarTiempo: (PedidoEntity, String) -> Unit,
    onCambiarEstado: (PedidoEntity) -> Unit,
    onSolicitarEliminar: (PedidoEntity) -> Unit,
    onConfirmarEliminar: () -> Unit,
    onCancelarEliminar: () -> Unit,
    onNavegarAtras: () -> Unit
) {
    val snackbarHostState = remember { SnackbarHostState() }
    val totalCarrito = carrito.sumOf { it.platillo.precio * it.cantidad }

    // El Admin ve TODOS los pedidos; el Cliente solo los suyos
    val pedidosVisibles = remember(pedidos, esAdmin, correoUsuarioActivo) {
        if (esAdmin) {
            pedidos
        } else {
            val correoFiltro = correoUsuarioActivo ?: "invitado@local.com"
            pedidos.filter { it.correoCliente.equals(correoFiltro, ignoreCase = true) }
        }
    }

    val opcionesTiempo = listOf("15 min", "25 min", "40 min", "60 min")

    LaunchedEffect(mensaje) {
        if (mensaje != null) {
            snackbarHostState.showSnackbar(mensaje)
            onConsumirMensaje()
        }
    }

    if (pedidoAEliminar != null) {
        AlertDialog(
            onDismissRequest = onCancelarEliminar,
            title = { Text("Eliminar pedido", fontWeight = FontWeight.Bold, color = TextoOscuro) },
            text = { Text("¿Seguro que deseas eliminar el pedido #${pedidoAEliminar.id} de ${pedidoAEliminar.cliente}?", color = TextoSecundario) },
            confirmButton = {
                Button(
                    onClick = onConfirmarEliminar,
                    colors = ButtonDefaults.buttonColors(containerColor = RojoEliminar, contentColor = Color.White)
                ) { Text("Eliminar", fontWeight = FontWeight.Bold) }
            },
            dismissButton = {
                TextButton(onClick = onCancelarEliminar) { Text("Cancelar", color = TextoOscuro) }
            }
        )
    }

    Scaffold(
        containerColor = FondoClaroWeb,
        topBar = {
            TopAppBar(
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = AzulMarinoNavbar,
                    titleContentColor = Color.White,
                    navigationIconContentColor = Color.White
                ),
                title = {
                    Text(
                        text = if (esAdmin) "Gestión de Pedidos (Admin)" else "Mi Carrito y Pedidos",
                        fontWeight = FontWeight.Bold,
                        color = Color.White
                    )
                },
                navigationIcon = {
                    IconButton(onClick = onNavegarAtras) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Regresar")
                    }
                }
            )
        },
        snackbarHost = { SnackbarHost(hostState = snackbarHostState) }
    ) { innerPadding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            // SECCIÓN 1: CARRITO ACTUAL (solo visible si no es admin o si el admin tiene algo en el carrito)
            if (!esAdmin || carrito.isNotEmpty()) {
                item {
                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(16.dp),
                        colors = CardDefaults.cardColors(containerColor = BlancoTarjeta),
                        elevation = CardDefaults.cardElevation(defaultElevation = 3.dp)
                    ) {
                        Column(modifier = Modifier.padding(16.dp)) {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Icon(Icons.Default.ShoppingCart, contentDescription = null, tint = NaranjaPromo)
                                Spacer(modifier = Modifier.width(8.dp))
                                Text(
                                    text = "Carrito actual (${carrito.sumOf { it.cantidad }} productos)",
                                    style = MaterialTheme.typography.titleMedium,
                                    fontWeight = FontWeight.Bold,
                                    color = TextoOscuro
                                )
                            }

                            Spacer(modifier = Modifier.height(10.dp))

                            if (carrito.isEmpty()) {
                                Text(
                                    text = "Tu carrito está vacío. Regresa al menú y toca \"+ Ordenar\" en tus platillos favoritos.",
                                    style = MaterialTheme.typography.bodyMedium,
                                    color = TextoSecundario
                                )
                            } else {
                                carrito.forEach { item ->
                                    Row(
                                        modifier = Modifier
                                            .fillMaxWidth()
                                            .padding(vertical = 6.dp),
                                        horizontalArrangement = Arrangement.SpaceBetween,
                                        verticalAlignment = Alignment.CenterVertically
                                    ) {
                                        Column(modifier = Modifier.weight(1f)) {
                                            Text(item.platillo.nombre, fontWeight = FontWeight.Bold, color = TextoOscuro)
                                            Text(
                                                text = String.format(Locale("es", "MX"), "$%.2f c/u", item.platillo.precio),
                                                style = MaterialTheme.typography.bodySmall,
                                                color = TextoSecundario
                                            )
                                        }
                                        Row(verticalAlignment = Alignment.CenterVertically) {
                                            IconButton(onClick = { onQuitarUno(item.platillo.id) }) {
                                                Icon(Icons.Default.Remove, contentDescription = "Quitar", tint = RojoEliminar)
                                            }
                                            Text("${item.cantidad}", fontWeight = FontWeight.Bold, color = TextoOscuro)
                                            IconButton(onClick = { onAgregarUno(item.platillo) }) {
                                                Icon(Icons.Default.Add, contentDescription = "Agregar", tint = TurquesaMenu)
                                            }
                                        }
                                    }
                                    HorizontalDivider(color = Color(0xFFE2E8F0))
                                }

                                Spacer(modifier = Modifier.height(12.dp))

                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.SpaceBetween,
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Text("Total a pagar:", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold, color = TextoOscuro)
                                    Text(
                                        text = String.format(Locale("es", "MX"), "$%.2f", totalCarrito),
                                        style = MaterialTheme.typography.titleLarge,
                                        fontWeight = FontWeight.ExtraBold,
                                        color = TurquesaMenu
                                    )
                                }

                                Spacer(modifier = Modifier.height(12.dp))

                                Button(
                                    onClick = onConfirmarPedido,
                                    colors = ButtonDefaults.buttonColors(containerColor = TurquesaMenu, contentColor = Color.White),
                                    shape = RoundedCornerShape(10.dp),
                                    modifier = Modifier.fillMaxWidth().height(48.dp)
                                ) {
                                    Text("Confirmar y realizar pedido", fontWeight = FontWeight.Bold)
                                }
                            }
                        }
                    }
                }
            }

            // SECCIÓN 2: PEDIDOS (Todos para Admin / Propios para Cliente)
            item {
                Text(
                    text = if (esAdmin) "Pedidos recibidos (${pedidosVisibles.size})" else "Mis pedidos (${pedidosVisibles.size})",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.ExtraBold,
                    color = TextoOscuro
                )
            }

            if (pedidosVisibles.isEmpty()) {
                item {
                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        colors = CardDefaults.cardColors(containerColor = BlancoTarjeta)
                    ) {
                        Text(
                            text = if (esAdmin) "Aún no se han recibido pedidos." else "Aún no tienes pedidos realizados.",
                            modifier = Modifier.padding(20.dp),
                            color = TextoSecundario
                        )
                    }
                }
            } else {
                items(pedidosVisibles, key = { it.id }) { pedido ->
                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(14.dp),
                        colors = CardDefaults.cardColors(containerColor = BlancoTarjeta),
                        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
                    ) {
                        Column(modifier = Modifier.padding(16.dp)) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Column {
                                    Text("Pedido #${pedido.id} • ${pedido.cliente}", fontWeight = FontWeight.Bold, color = TextoOscuro)
                                    Text(pedido.fecha, style = MaterialTheme.typography.labelSmall, color = TextoSecundario)
                                }
                                Surface(
                                    color = if (pedido.estado == "entregado") TurquesaMenu.copy(alpha = 0.15f) else NaranjaPromo.copy(alpha = 0.15f),
                                    shape = RoundedCornerShape(50)
                                ) {
                                    Text(
                                        text = pedido.estado.uppercase(),
                                        color = if (pedido.estado == "entregado") TurquesaMenu else NaranjaPromo,
                                        style = MaterialTheme.typography.labelSmall,
                                        fontWeight = FontWeight.Bold,
                                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                                    )
                                }
                            }

                            Spacer(modifier = Modifier.height(8.dp))

                            // Banner de Tiempo Estimado
                            Surface(
                                color = AzulChipCategoria.copy(alpha = 0.10f),
                                shape = RoundedCornerShape(8.dp),
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                Row(
                                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp),
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Icon(
                                        imageVector = Icons.Default.AccessTime,
                                        contentDescription = null,
                                        tint = AzulChipCategoria,
                                        modifier = Modifier.size(16.dp)
                                    )
                                    Spacer(modifier = Modifier.width(6.dp))
                                    Text(
                                        text = "Tiempo estimado: ${pedido.tiempoEstimado}",
                                        style = MaterialTheme.typography.labelMedium,
                                        fontWeight = FontWeight.Bold,
                                        color = AzulChipCategoria
                                    )
                                }
                            }

                            Spacer(modifier = Modifier.height(8.dp))
                            Text(pedido.resumenProductos, style = MaterialTheme.typography.bodySmall, color = TextoSecundario)
                            Spacer(modifier = Modifier.height(8.dp))
                            Text(
                                text = "Total: ${String.format(Locale("es", "MX"), "$%.2f", pedido.total)}",
                                fontWeight = FontWeight.ExtraBold,
                                color = TextoOscuro
                            )

                            if (esAdmin) {
                                Spacer(modifier = Modifier.height(10.dp))
                                HorizontalDivider(color = Color(0xFFE2E8F0))
                                Spacer(modifier = Modifier.height(8.dp))

                                Text(
                                    text = "Asignar tiempo estimado:",
                                    style = MaterialTheme.typography.labelMedium,
                                    fontWeight = FontWeight.Bold,
                                    color = TextoOscuro
                                )
                                Spacer(modifier = Modifier.height(6.dp))
                                LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                    items(opcionesTiempo) { tiempo ->
                                        FilterChip(
                                            selected = pedido.tiempoEstimado == tiempo,
                                            onClick = { onAsignarTiempo(pedido, tiempo) },
                                            label = { Text(tiempo) },
                                            colors = FilterChipDefaults.filterChipColors(
                                                selectedContainerColor = TurquesaMenu,
                                                selectedLabelColor = Color.White
                                            )
                                        )
                                    }
                                }

                                Spacer(modifier = Modifier.height(8.dp))
                                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.End) {
                                    Button(
                                        onClick = { onCambiarEstado(pedido) },
                                        colors = ButtonDefaults.buttonColors(containerColor = AzulChipCategoria, contentColor = Color.White),
                                        shape = RoundedCornerShape(8.dp)
                                    ) {
                                        Icon(Icons.Default.CheckCircle, contentDescription = null, modifier = Modifier.size(16.dp))
                                        Spacer(modifier = Modifier.width(6.dp))
                                        Text(if (pedido.estado == "preparando") "Marcar Entregado" else "Marcar Preparando")
                                    }
                                    Spacer(modifier = Modifier.width(8.dp))
                                    Button(
                                        onClick = { onSolicitarEliminar(pedido) },
                                        colors = ButtonDefaults.buttonColors(containerColor = RojoEliminar, contentColor = Color.White),
                                        shape = RoundedCornerShape(8.dp)
                                    ) {
                                        Icon(Icons.Outlined.Delete, contentDescription = null, modifier = Modifier.size(16.dp))
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}