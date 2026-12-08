package com.example.elchinaloense.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ExitToApp
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.People
import androidx.compose.material.icons.outlined.RestaurantMenu
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.example.elchinaloense.data.local.PlatilloEntity
import com.example.elchinaloense.ui.components.BannerPromocionWeb
import com.example.elchinaloense.ui.components.DialogoConfirmarEliminacion
import com.example.elchinaloense.ui.components.MapaUbicacionRestaurante
import com.example.elchinaloense.ui.components.TarjetaPlatillo
import com.example.elchinaloense.ui.theme.*

@OptIn(ExperimentalMaterial3Api::class)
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
    onIrAUsuariosClick: () -> Unit,
    onCerrarSesionClick: () -> Unit
) {
    val snackbarHostState = remember { SnackbarHostState() }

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
            TopAppBar(
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = AzulMarinoNavbar,
                    titleContentColor = Color.White,
                    actionIconContentColor = Color.White
                ),
                title = {
                    Column {
                        Text(
                            text = "El Chinaloense Oficial",
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold,
                            color = Color.White
                        )
                        Text(
                            text = when {
                                !nombreUsuarioActivo.isNullOrBlank() && esAdmin ->
                                    "Admin: $nombreUsuarioActivo • ${platillos.size} platillos"
                                !nombreUsuarioActivo.isNullOrBlank() ->
                                    "Hola, $nombreUsuarioActivo • Menú disponible"
                                else ->
                                    "Mariscos estilo Sinaloa • ${platillos.size} platillos"
                            },
                            style = MaterialTheme.typography.labelSmall,
                            color = Color.White.copy(alpha = 0.75f)
                        )
                    }
                },
                actions = {
                    if (esAdmin) {
                        IconButton(onClick = onIrAUsuariosClick) {
                            Icon(
                                imageVector = Icons.Default.People,
                                contentDescription = "Gestión de Usuarios"
                            )
                        }
                    }
                    IconButton(onClick = onCerrarSesionClick) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ExitToApp,
                            contentDescription = "Cerrar sesión"
                        )
                    }
                }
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
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding),
            contentPadding = PaddingValues(
                start = 16.dp,
                end = 16.dp,
                top = 14.dp,
                bottom = 88.dp
            ),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            item {
                MapaUbicacionRestaurante()
            }

            item {
                BannerPromocionWeb()
            }

            item {
                Text(
                    text = if (esAdmin) "Menú registrado" else "Nuestro menú",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold,
                    color = TextoOscuro,
                    modifier = Modifier.padding(top = 4.dp)
                )
            }

            if (platillos.isEmpty()) {
                item {
                    Card(
                        modifier = Modifier.fillMaxWidth(),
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
                                text = "No hay platillos registrados aún",
                                style = MaterialTheme.typography.titleMedium,
                                fontWeight = FontWeight.SemiBold,
                                color = TextoOscuro
                            )
                            Spacer(modifier = Modifier.height(4.dp))
                            Text(
                                text = if (esAdmin) {
                                    "Toca \"Nuevo platillo\" para agregar el primer registro local."
                                } else {
                                    "Pronto agregaremos nuestros platillos disponibles."
                                },
                                style = MaterialTheme.typography.bodyMedium,
                                color = TextoSecundario,
                                textAlign = TextAlign.Center
                            )
                        }
                    }
                }
            } else {
                items(
                    items = platillos,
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