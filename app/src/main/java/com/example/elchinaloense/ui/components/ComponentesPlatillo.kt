package com.example.elchinaloense.ui.components

import android.content.Context
import android.content.Intent
import android.graphics.drawable.GradientDrawable
import android.net.Uri
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.Restaurant
import androidx.compose.material.icons.outlined.Delete
import androidx.compose.material.icons.outlined.Edit
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.viewinterop.AndroidView
import com.example.elchinaloense.data.local.PlatilloEntity
import com.example.elchinaloense.ui.theme.AmbarEditar
import com.example.elchinaloense.ui.theme.AzulChipCategoria
import com.example.elchinaloense.ui.theme.AzulMarinoNavbar
import com.example.elchinaloense.ui.theme.BlancoTarjeta
import com.example.elchinaloense.ui.theme.NaranjaPromo
import com.example.elchinaloense.ui.theme.RojoEliminar
import com.example.elchinaloense.ui.theme.TextoOscuro
import com.example.elchinaloense.ui.theme.TextoSecundario
import com.example.elchinaloense.ui.theme.TurquesaMenu
import org.osmdroid.config.Configuration
import org.osmdroid.tileprovider.tilesource.XYTileSource
import org.osmdroid.util.GeoPoint
import org.osmdroid.util.MapTileIndex
import org.osmdroid.views.MapView
import org.osmdroid.views.overlay.Marker
import java.util.Locale

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun NavbarEstiloWeb(
    nombreUsuarioActivo: String?,
    esAdmin: Boolean,
    cantidadCarrito: Int,
    onInicioClick: () -> Unit,
    onVerMenuClick: () -> Unit,
    onPedidosClick: () -> Unit,
    onLoginClick: () -> Unit,
    onRegistroClick: () -> Unit,
    onUsuariosClick: () -> Unit,
    onCerrarSesionClick: () -> Unit
) {
    Surface(
        color = AzulMarinoNavbar,
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .statusBarsPadding()
                .padding(horizontal = 16.dp, vertical = 12.dp)
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(
                    text = "🦐 El Chinaloense Oficial",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold,
                    color = Color.White
                )
            }

            Spacer(modifier = Modifier.height(10.dp))

            FlowRow(
                horizontalArrangement = Arrangement.spacedBy(14.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(
                    text = "Inicio",
                    color = Color.White,
                    style = MaterialTheme.typography.labelLarge,
                    fontWeight = FontWeight.SemiBold,
                    modifier = Modifier.clickable { onInicioClick() }
                )
                Text(
                    text = "Menú ▼",
                    color = Color.White,
                    style = MaterialTheme.typography.labelLarge,
                    fontWeight = FontWeight.SemiBold,
                    modifier = Modifier.clickable { onVerMenuClick() }
                )
                Text(
                    text = "Mis pedidos",
                    color = Color.White,
                    style = MaterialTheme.typography.labelLarge,
                    fontWeight = FontWeight.SemiBold,
                    modifier = Modifier.clickable { onPedidosClick() }
                )
                Text(
                    text = if (cantidadCarrito > 0) "🛒 Carrito ($cantidadCarrito)" else "🛒 Carrito",
                    color = Color(0xFFFACC15),
                    style = MaterialTheme.typography.labelLarge,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.clickable { onPedidosClick() }
                )

                if (nombreUsuarioActivo == null) {
                    Text(
                        text = "Iniciar Sesión",
                        color = Color.White,
                        style = MaterialTheme.typography.labelLarge,
                        fontWeight = FontWeight.SemiBold,
                        modifier = Modifier.clickable { onLoginClick() }
                    )
                    Text(
                        text = "Registro",
                        color = Color.White,
                        style = MaterialTheme.typography.labelLarge,
                        fontWeight = FontWeight.SemiBold,
                        modifier = Modifier.clickable { onRegistroClick() }
                    )
                } else {
                    if (esAdmin) {
                        Text(
                            text = "Usuarios (CRUD)",
                            color = Color(0xFFFACC15),
                            style = MaterialTheme.typography.labelLarge,
                            fontWeight = FontWeight.Bold,
                            modifier = Modifier.clickable { onUsuariosClick() }
                        )
                    }
                    Text(
                        text = "Hola, $nombreUsuarioActivo (Salir)",
                        color = Color(0xFF5EEAD4),
                        style = MaterialTheme.typography.labelLarge,
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier.clickable { onCerrarSesionClick() }
                    )
                }
            }
        }
    }
}

@Composable
fun HeroBannerWeb(
    nombreUsuarioActivo: String?,
    onVerMenuClick: () -> Unit,
    onIniciarSesionClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier
            .fillMaxWidth()
            .background(
                brush = Brush.verticalGradient(
                    colors = listOf(
                        Color(0xFF0F2922),
                        Color(0xFF1E3A2F),
                        Color(0xFF0F172A)
                    )
                )
            )
            .padding(horizontal = 20.dp, vertical = 34.dp),
        contentAlignment = Alignment.Center
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(
                text = "El Chinaloense Oficial",
                style = MaterialTheme.typography.headlineMedium,
                fontWeight = FontWeight.ExtraBold,
                color = Color.White,
                textAlign = TextAlign.Center
            )
            Spacer(modifier = Modifier.height(6.dp))
            Text(
                text = "Mariscos estilo Sinaloa, frescos y auténticos",
                style = MaterialTheme.typography.bodyMedium,
                color = Color.White.copy(alpha = 0.92f),
                textAlign = TextAlign.Center
            )
            Spacer(modifier = Modifier.height(20.dp))

            Row(
                horizontalArrangement = Arrangement.spacedBy(12.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Button(
                    onClick = onVerMenuClick,
                    colors = ButtonDefaults.buttonColors(
                        containerColor = TurquesaMenu,
                        contentColor = Color.White
                    ),
                    shape = RoundedCornerShape(8.dp),
                    contentPadding = PaddingValues(horizontal = 20.dp, vertical = 10.dp)
                ) {
                    Text(
                        text = "Ver Menú",
                        fontWeight = FontWeight.Bold,
                        fontSize = 14.sp
                    )
                }

                Button(
                    onClick = onIniciarSesionClick,
                    colors = ButtonDefaults.buttonColors(
                        containerColor = NaranjaPromo,
                        contentColor = Color.White
                    ),
                    shape = RoundedCornerShape(8.dp),
                    contentPadding = PaddingValues(horizontal = 20.dp, vertical = 10.dp)
                ) {
                    Text(
                        text = if (nombreUsuarioActivo == null) "Iniciar Sesión" else "Mi Cuenta",
                        fontWeight = FontWeight.Bold,
                        fontSize = 14.sp
                    )
                }
            }
        }
    }
}

@Composable
fun SeccionPopularesWeb(
    platillos: List<PlatilloEntity>,
    onPlatilloClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val destacados = platillos.take(5)
    Column(
        modifier = modifier
            .fillMaxWidth()
            .padding(vertical = 8.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = "Platillos populares ⭐",
            style = MaterialTheme.typography.titleLarge,
            fontWeight = FontWeight.ExtraBold,
            color = TextoOscuro,
            textAlign = TextAlign.Center
        )

        if (destacados.isNotEmpty()) {
            Spacer(modifier = Modifier.height(14.dp))
            LazyRow(
                contentPadding = PaddingValues(horizontal = 16.dp),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                items(destacados, key = { "pop_${it.id}" }) { item ->
                    val precio = String.format(Locale("es", "MX"), "$%.2f", item.precio)
                    Card(
                        modifier = Modifier
                            .width(210.dp)
                            .clickable { onPlatilloClick() },
                        shape = RoundedCornerShape(14.dp),
                        colors = CardDefaults.cardColors(containerColor = BlancoTarjeta),
                        elevation = CardDefaults.cardElevation(defaultElevation = 3.dp)
                    ) {
                        Column(modifier = Modifier.padding(14.dp)) {
                            Surface(
                                color = AzulChipCategoria.copy(alpha = 0.12f),
                                shape = RoundedCornerShape(50)
                            ) {
                                Text(
                                    text = item.categoria,
                                    style = MaterialTheme.typography.labelSmall,
                                    fontWeight = FontWeight.Bold,
                                    color = AzulChipCategoria,
                                    modifier = Modifier.padding(horizontal = 8.dp, vertical = 2.dp)
                                )
                            }
                            Spacer(modifier = Modifier.height(8.dp))
                            Text(
                                text = item.nombre,
                                style = MaterialTheme.typography.titleSmall,
                                fontWeight = FontWeight.Bold,
                                color = TextoOscuro,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis
                            )
                            Spacer(modifier = Modifier.height(4.dp))
                            Text(
                                text = item.descripcion,
                                style = MaterialTheme.typography.bodySmall,
                                color = TextoSecundario,
                                maxLines = 2,
                                overflow = TextOverflow.Ellipsis
                            )
                            Spacer(modifier = Modifier.height(8.dp))
                            Text(
                                text = precio,
                                style = MaterialTheme.typography.titleSmall,
                                fontWeight = FontWeight.ExtraBold,
                                color = TurquesaMenu
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun BannerPromocionWeb(
    onOrdenarAhoraClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp),
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(containerColor = NaranjaPromo),
        elevation = CardDefaults.cardElevation(defaultElevation = 3.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 20.dp, vertical = 22.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = "Promoción del día",
                style = MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.ExtraBold,
                color = Color.White,
                textAlign = TextAlign.Center
            )
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = "Ordena cualquier aguachile y recibe una bebida gratis",
                style = MaterialTheme.typography.bodyMedium,
                color = Color.White.copy(alpha = 0.95f),
                textAlign = TextAlign.Center
            )
            Spacer(modifier = Modifier.height(16.dp))
            Button(
                onClick = onOrdenarAhoraClick,
                colors = ButtonDefaults.buttonColors(
                    containerColor = TurquesaMenu,
                    contentColor = Color.White
                ),
                shape = RoundedCornerShape(8.dp),
                contentPadding = PaddingValues(horizontal = 24.dp, vertical = 10.dp)
            ) {
                Text(
                    text = "Ordenar ahora",
                    fontWeight = FontWeight.Bold,
                    fontSize = 14.sp
                )
            }
        }
    }
}

@Composable
fun CampoFormularioPlatillo(
    valor: String,
    onValorChange: (String) -> Unit,
    etiqueta: String,
    errorMensaje: String?,
    modifier: Modifier = Modifier,
    keyboardType: KeyboardType = KeyboardType.Text,
    singleLine: Boolean = true,
    minLines: Int = 1
) {
    Column(modifier = modifier.fillMaxWidth()) {
        OutlinedTextField(
            value = valor,
            onValueChange = onValorChange,
            label = { Text(etiqueta) },
            isError = errorMensaje != null,
            singleLine = singleLine,
            minLines = minLines,
            keyboardOptions = KeyboardOptions(keyboardType = keyboardType),
            modifier = Modifier.fillMaxWidth(),
            supportingText = {
                if (errorMensaje != null) {
                    Text(
                        text = errorMensaje,
                        color = MaterialTheme.colorScheme.error,
                        style = MaterialTheme.typography.bodySmall
                    )
                }
            }
        )
    }
}

@Composable
fun MapaUbicacionRestaurante(
    latitud: Double = 22.160348093047254,
    longitud: Double = -101.01145177327075,
    modifier: Modifier = Modifier
) {
    val context = LocalContext.current

    Card(
        modifier = modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = BlancoTarjeta),
        elevation = CardDefaults.cardElevation(defaultElevation = 3.dp)
    ) {
        Column(modifier = Modifier.padding(14.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(
                    imageVector = Icons.Default.LocationOn,
                    contentDescription = null,
                    tint = NaranjaPromo,
                    modifier = Modifier.size(20.dp)
                )
                Spacer(modifier = Modifier.width(6.dp))
                Column {
                    Text(
                        text = "Ubicación del restaurante",
                        style = MaterialTheme.typography.titleSmall,
                        fontWeight = FontWeight.Bold,
                        color = TextoOscuro
                    )
                    Text(
                        text = "Mapa interactivo • San Luis Potosí",
                        style = MaterialTheme.typography.labelSmall,
                        color = TextoSecundario
                    )
                }
            }

            Spacer(modifier = Modifier.height(10.dp))

            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(175.dp)
                    .clip(RoundedCornerShape(12.dp))
            ) {
                AndroidView(
                    modifier = Modifier.fillMaxSize(),
                    factory = { ctx ->
                        val osmConfig = Configuration.getInstance()
                        osmConfig.userAgentValue = "ElChinaloenseApp/1.0"
                        osmConfig.load(ctx, ctx.getSharedPreferences("osmdroid", Context.MODE_PRIVATE))

                        MapView(ctx).apply {
                            setTileSource(
                                object : XYTileSource(
                                    "ArcGISStreetMap",
                                    0,
                                    18,
                                    256,
                                    ".png",
                                    arrayOf("https://server.arcgisonline.com/ArcGIS/rest/services/World_Street_Map/MapServer/tile/")
                                ) {
                                    override fun getTileURLString(pMapTileIndex: Long): String {
                                        val zoom = MapTileIndex.getZoom(pMapTileIndex)
                                        val x = MapTileIndex.getX(pMapTileIndex)
                                        val y = MapTileIndex.getY(pMapTileIndex)
                                        return "$baseUrl$zoom/$y/$x"
                                    }
                                }
                            )
                            setMultiTouchControls(true)

                            val puntoRestaurante = GeoPoint(latitud, longitud)
                            controller.setZoom(16.5)
                            controller.setCenter(puntoRestaurante)

                            val marcador = Marker(this).apply {
                                position = puntoRestaurante
                                setAnchor(Marker.ANCHOR_CENTER, Marker.ANCHOR_CENTER)
                                title = "El Chinaloense Oficial"
                                snippet = "Mariscos estilo Sinaloa, frescos y auténticos"

                                val circuloAmarillo = GradientDrawable().apply {
                                    shape = GradientDrawable.OVAL
                                    setColor(Color(0xFFFACC15).toArgb())
                                    setStroke(6, android.graphics.Color.WHITE)
                                    setSize(46, 46)
                                }
                                icon = circuloAmarillo
                            }
                            overlays.add(marcador)
                        }
                    }
                )
            }

            Spacer(modifier = Modifier.height(10.dp))

            Button(
                onClick = {
                    val uri = Uri.parse("google.navigation:q=$latitud,$longitud")
                    val mapIntent = Intent(Intent.ACTION_VIEW, uri).apply {
                        setPackage("com.google.android.apps.maps")
                    }
                    try {
                        context.startActivity(mapIntent)
                    } catch (e: Exception) {
                        val fallbackUri = Uri.parse("geo:$latitud,$longitud?q=$latitud,$longitud(El+Chinaloense+Oficial)")
                        context.startActivity(Intent(Intent.ACTION_VIEW, fallbackUri))
                    }
                },
                colors = ButtonDefaults.buttonColors(
                    containerColor = NaranjaPromo,
                    contentColor = Color.White
                ),
                shape = RoundedCornerShape(10.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                Icon(
                    imageVector = Icons.Default.LocationOn,
                    contentDescription = null,
                    modifier = Modifier.size(18.dp)
                )
                Spacer(modifier = Modifier.width(6.dp))
                Text(
                    text = "Cómo llegar (Trazar ruta)",
                    fontWeight = FontWeight.Bold
                )
            }
        }
    }
}

@Composable
fun TarjetaPlatillo(
    platillo: PlatilloEntity,
    esAdmin: Boolean,
    onAgregarCarritoClick: (PlatilloEntity) -> Unit,
    onEditarClick: (PlatilloEntity) -> Unit,
    onEliminarClick: (PlatilloEntity) -> Unit,
    modifier: Modifier = Modifier
) {
    val precioFormateado = String.format(Locale("es", "MX"), "$%.2f", platillo.precio)

    Card(
        modifier = modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp),
        shape = RoundedCornerShape(14.dp),
        colors = CardDefaults.cardColors(containerColor = BlancoTarjeta),
        elevation = CardDefaults.cardElevation(defaultElevation = 3.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.Top
            ) {
                Row(
                    modifier = Modifier.weight(1f),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Box(
                        modifier = Modifier
                            .size(44.dp)
                            .clip(RoundedCornerShape(10.dp))
                            .background(AzulMarinoNavbar.copy(alpha = 0.08f)),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            imageVector = Icons.Default.Restaurant,
                            contentDescription = null,
                            tint = AzulMarinoNavbar,
                            modifier = Modifier.size(24.dp)
                        )
                    }
                    Spacer(modifier = Modifier.width(12.dp))
                    Column {
                        Text(
                            text = platillo.nombre,
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold,
                            color = TextoOscuro
                        )
                        Spacer(modifier = Modifier.height(4.dp))
                        Surface(
                            color = AzulChipCategoria.copy(alpha = 0.12f),
                            shape = RoundedCornerShape(50)
                        ) {
                            Text(
                                text = platillo.categoria,
                                style = MaterialTheme.typography.labelMedium,
                                fontWeight = FontWeight.SemiBold,
                                color = AzulChipCategoria,
                                modifier = Modifier.padding(horizontal = 10.dp, vertical = 3.dp)
                            )
                        }
                    }
                }

                Spacer(modifier = Modifier.width(12.dp))

                Text(
                    text = precioFormateado,
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.ExtraBold,
                    color = TurquesaMenu
                )
            }

            Spacer(modifier = Modifier.height(10.dp))

            Text(
                text = platillo.descripcion,
                style = MaterialTheme.typography.bodyMedium,
                color = TextoSecundario,
                maxLines = 3,
                overflow = TextOverflow.Ellipsis
            )

            Spacer(modifier = Modifier.height(14.dp))
            HorizontalDivider(color = Color(0xFFE2E8F0))
            Spacer(modifier = Modifier.height(10.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp, Alignment.End),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Button(
                    onClick = { onAgregarCarritoClick(platillo) },
                    colors = ButtonDefaults.buttonColors(
                        containerColor = TurquesaMenu,
                        contentColor = Color.White
                    ),
                    shape = RoundedCornerShape(8.dp),
                    contentPadding = PaddingValues(horizontal = 12.dp, vertical = 6.dp)
                ) {
                    Text("+ Ordenar", fontWeight = FontWeight.Bold)
                }

                if (esAdmin) {
                    Button(
                        onClick = { onEditarClick(platillo) },
                        colors = ButtonDefaults.buttonColors(
                            containerColor = AmbarEditar,
                            contentColor = Color.White
                        ),
                        shape = RoundedCornerShape(8.dp),
                        contentPadding = PaddingValues(horizontal = 12.dp, vertical = 6.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Outlined.Edit,
                            contentDescription = "Editar",
                            modifier = Modifier.size(16.dp)
                        )
                        Spacer(modifier = Modifier.width(4.dp))
                        Text("Editar", fontWeight = FontWeight.Bold)
                    }

                    Button(
                        onClick = { onEliminarClick(platillo) },
                        colors = ButtonDefaults.buttonColors(
                            containerColor = RojoEliminar,
                            contentColor = Color.White
                        ),
                        shape = RoundedCornerShape(8.dp),
                        contentPadding = PaddingValues(horizontal = 12.dp, vertical = 6.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Outlined.Delete,
                            contentDescription = "Eliminar",
                            modifier = Modifier.size(16.dp)
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun DialogoConfirmarEliminacion(
    platillo: PlatilloEntity,
    onConfirmar: () -> Unit,
    onCancelar: () -> Unit
) {
    AlertDialog(
        onDismissRequest = onCancelar,
        title = {
            Text(
                text = "Confirmar eliminación",
                fontWeight = FontWeight.Bold,
                color = TextoOscuro
            )
        },
        text = {
            Text(
                text = "¿Seguro que deseas eliminar \"${platillo.nombre}\" de la base de datos local? Esta acción no se puede deshacer.",
                color = TextoSecundario
            )
        },
        confirmButton = {
            Button(
                onClick = onConfirmar,
                colors = ButtonDefaults.buttonColors(
                    containerColor = RojoEliminar,
                    contentColor = Color.White
                )
            ) {
                Text("Eliminar", fontWeight = FontWeight.Bold)
            }
        },
        dismissButton = {
            TextButton(onClick = onCancelar) {
                Text("Cancelar", color = TextoOscuro)
            }
        }
    )
}