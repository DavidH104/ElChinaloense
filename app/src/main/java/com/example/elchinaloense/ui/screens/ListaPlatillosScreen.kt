package com.example.elchinaloense.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.outlined.RestaurantMenu
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExtendedFloatingActionButton
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.example.elchinaloense.data.local.PlatilloEntity
import com.example.elchinaloense.ui.components.BannerPromocionWeb
import com.example.elchinaloense.ui.components.DialogoConfirmarEliminacion
import com.example.elchinaloense.ui.components.HeroBannerWeb
import com.example.elchinaloense.ui.components.MapaUbicacionRestaurante
import com.example.elchinaloense.ui.components.NavbarEstiloWeb
import com.example.elchinaloense.ui.components.SeccionPopularesWeb
import com.example.elchinaloense.ui.components.TarjetaPlatillo
import com.example.elchinaloense.ui.theme.AzulChipCategoria
import com.example.elchinaloense.ui.theme.BlancoTarjeta
import com.example.elchinaloense.ui.theme.FondoClaroWeb
import com.example.elchinaloense.ui.theme.TextoOscuro
import com.example.elchinaloense.ui.theme.TextoSecundario
import com.example.elchinaloense.ui.theme.TurquesaMenu
import kotlinx.coroutines.launch

@Composable
fun ListaPlatillosScreen(
    nombreUsuarioActivo: String?,
    esAdmin: Boolean,
    platillos: List<PlatilloEntity>,
    platilloAEliminar: PlatilloEntity?,
    mensajeGeneral: String?,
    onConsumirMensaje: () -> Unit,
    onAgregarClick: () -> Unit,
    onEditarClick: (Int) -> Unit,
    onSolicitarEliminar: (PlatilloEntity) -> Unit,
    onConfirmarEliminar: () -> Unit,
    onCancelarEliminar: () -> Unit,
    onIrALoginClick: () -> Unit,
    onIrARegistroClick: () -> Unit,
    onIrAUsuariosClick: () -> Unit,
    onCerrarSesionClick: () -> Unit
) {
    val snackbarHostState = remember { SnackbarHostState() }
    val listState = rememberLazyListState()
    val coroutineScope = rememberCoroutineScope()
    var categoriaSeleccionada by remember { mutableStateOf("Todos") }

    val categoriasDisponibles = remember(platillos) {
        listOf("Todos") + platillos.map { it.categoria }.distinct()
    }

    val platillosFiltrados = remember(platillos, categoriaSeleccionada) {
        if (categoriaSeleccionada == "Todos") platillos
        else platillos.filter { it.categoria.equals(categoriaSeleccionada, ignoreCase = true) }
    }

    LaunchedEffect(mensajeGeneral) {
        if (mensajeGeneral != null) {
            snackbarHostState.showSnackbar(mensajeGeneral)
            onConsumirMensaje()
        }
    }

    if (platilloAEliminar != null) {
        DialogoConfirmarEliminacion(
            platillo = platilloAEliminar,
            onConfirmar = onConfirmarEliminar,
            onCancelar = onCancelarEliminar
        )
    }

    Scaffold(
        containerColor = FondoClaroWeb,
        topBar = {
            NavbarEstiloWeb(
                nombreUsuarioActivo = nombreUsuarioActivo,
                esAdmin = esAdmin,
                onInicioClick = {
                    coroutineScope.launch { listState.animateScrollToItem(0) }
                },
                onVerMenuClick = {
                    coroutineScope.launch { listState.animateScrollToItem(4) }
                },
                onLoginClick = onIrALoginClick,
                onRegistroClick = onIrARegistroClick,
                onUsuariosClick = onIrAUsuariosClick,
                onCerrarSesionClick = onCerrarSesionClick
            )
        },
        snackbarHost = { SnackbarHost(hostState = snackbarHostState) },
        floatingActionButton = {
            if (esAdmin) {
                ExtendedFloatingActionButton(
                    onClick = onAgregarClick,
                    containerColor = TurquesaMenu,
                    contentColor = Color.White,
                    icon = {
                        Icon(
                            imageVector = Icons.Default.Add,
                            contentDescription = "Agregar platillo"
                        )
                    },
                    text = {
                        Text("Nuevo platillo", fontWeight = FontWeight.Bold)
                    }
                )
            }
        }
    ) { innerPadding ->
        LazyColumn(
            state = listState,
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding),
            contentPadding = PaddingValues(bottom = 88.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            // 1. Hero Banner estilo web
            item {
                HeroBannerWeb(
                    nombreUsuarioActivo = nombreUsuarioActivo,
                    onVerMenuClick = {
                        coroutineScope.launch { listState.animateScrollToItem(4) }
                    },
                    onIniciarSesionClick = onIrALoginClick
                )
            }

            // 2. Platillos populares ⭐
            item {
                SeccionPopularesWeb(
                    platillos = platillos,
                    onPlatilloClick = {
                        coroutineScope.launch { listState.animateScrollToItem(4) }
                    }
                )
            }

            // 3. Promoción del día (Naranja con botón Turquesa "Ordenar ahora")
            item {
                BannerPromocionWeb(
                    onOrdenarAhoraClick = {
                        categoriaSeleccionada = "Aguachiles"
                        coroutineScope.launch { listState.animateScrollToItem(4) }
                    }
                )
            }

            // 4. Mapa de ubicación del restaurante
            item {
                MapaUbicacionRestaurante()
            }

            // 5. Encabezado del menú + Filtro por categorías
            item {
                Column(modifier = Modifier.fillMaxWidth()) {
                    Text(
                        text = if (esAdmin) "Gestión del Menú (${platillosFiltrados.size})" else "Nuestro Menú (${platillosFiltrados.size})",
                        style = MaterialTheme.typography.titleLarge,
                        fontWeight = FontWeight.ExtraBold,
                        color = TextoOscuro,
                        modifier = Modifier.padding(horizontal = 16.dp)
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    LazyRow(
                        contentPadding = PaddingValues(horizontal = 16.dp),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        items(categoriasDisponibles) { cat ->
                            FilterChip(
                                selected = categoriaSeleccionada == cat,
                                onClick = { categoriaSeleccionada = cat },
                                label = { Text(cat) },
                                colors = FilterChipDefaults.filterChipColors(
                                    selectedContainerColor = AzulChipCategoria,
                                    selectedLabelColor = Color.White
                                )
                            )
                        }
                    }
                }
            }

            // 6. Lista de platillos
            if (platillosFiltrados.isEmpty()) {
                item {
                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 16.dp),
                        colors = CardDefaults.cardColors(containerColor = BlancoTarjeta)
                    ) {
                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(28.dp),
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {
                            Icon(
                                imageVector = Icons.Outlined.RestaurantMenu,
                                contentDescription = null,
                                modifier = Modifier.size(52.dp),
                                tint = TurquesaMenu
                            )
                            Spacer(modifier = Modifier.height(10.dp))
                            Text(
                                text = "No hay platillos en esta categoría",
                                style = MaterialTheme.typography.titleMedium,
                                fontWeight = FontWeight.SemiBold,
                                color = TextoOscuro
                            )
                            Spacer(modifier = Modifier.height(4.dp))
                            Text(
                                text = "Selecciona \"Todos\" para ver el menú completo.",
                                style = MaterialTheme.typography.bodyMedium,
                                color = TextoSecundario,
                                textAlign = TextAlign.Center
                            )
                        }
                    }
                }
            } else {
                items(
                    items = platillosFiltrados,
                    key = { it.id }
                ) { platillo ->
                    TarjetaPlatillo(
                        platillo = platillo,
                        esAdmin = esAdmin,
                        onEditarClick = { onEditarClick(it.id) },
                        onEliminarClick = onSolicitarEliminar
                    )
                }
            }
        }
    }
}