package com.example.elchinaloense.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import com.example.elchinaloense.ui.components.CampoFormularioPlatillo
import com.example.elchinaloense.ui.theme.AzulChipCategoria
import com.example.elchinaloense.ui.theme.AzulMarinoNavbar
import com.example.elchinaloense.ui.theme.BlancoTarjeta
import com.example.elchinaloense.ui.theme.FondoClaroWeb
import com.example.elchinaloense.ui.theme.TextoOscuro
import com.example.elchinaloense.ui.theme.TextoSecundario
import com.example.elchinaloense.ui.theme.TurquesaMenu
import com.example.elchinaloense.viewmodel.FormularioPlatilloState

private val CATEGORIAS_MENU_WEB = listOf(
    "Especialidades",
    "Sopas",
    "Aguachiles",
    "Cócteles",
    "Pescado al gusto",
    "Ceviches",
    "Tacos",
    "Camarones al gusto",
    "Bebidas"
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun FormularioScreen(
    estado: FormularioPlatilloState,
    onNombreChange: (String) -> Unit,
    onCategoriaChange: (String) -> Unit,
    onPrecioChange: (String) -> Unit,
    onDescripcionChange: (String) -> Unit,
    onGuardarClick: () -> Unit,
    onGuardadoCompletado: () -> Unit,
    onNavegarAtras: () -> Unit
) {
    val snackbarHostState = remember { SnackbarHostState() }

    LaunchedEffect(estado.guardadoExitoso) {
        if (estado.guardadoExitoso) {
            onGuardadoCompletado()
        }
    }

    LaunchedEffect(estado.mensajeEstado) {
        val mensaje = estado.mensajeEstado
        if (mensaje != null && !estado.guardadoExitoso) {
            snackbarHostState.showSnackbar(mensaje)
        }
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
                        text = if (estado.esEdicion) "Editar platillo" else "Nuevo platillo",
                        fontWeight = FontWeight.Bold,
                        color = Color.White
                    )
                },
                navigationIcon = {
                    IconButton(onClick = onNavegarAtras) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "Regresar"
                        )
                    }
                }
            )
        },
        snackbarHost = { SnackbarHost(hostState = snackbarHostState) }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(16.dp)
                .verticalScroll(rememberScrollState()),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(containerColor = BlancoTarjeta),
                elevation = CardDefaults.cardElevation(defaultElevation = 3.dp)
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Text(
                        text = if (estado.esEdicion) {
                            "Modifica los datos del platillo seleccionado."
                        } else {
                            "Completa los campos obligatorios (*) para agregar al menú local."
                        },
                        style = MaterialTheme.typography.bodyMedium,
                        color = TextoSecundario
                    )

                    Spacer(modifier = Modifier.height(4.dp))

                    CampoFormularioPlatillo(
                        valor = estado.nombre,
                        onValorChange = onNombreChange,
                        etiqueta = "Nombre del platillo *",
                        errorMensaje = estado.errorNombre,
                        keyboardType = KeyboardType.Text
                    )

                    Text(
                        text = "Selección rápida de categoría:",
                        style = MaterialTheme.typography.labelMedium,
                        fontWeight = FontWeight.SemiBold,
                        color = TextoOscuro
                    )

                    LazyRow(
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                        contentPadding = PaddingValues(vertical = 2.dp)
                    ) {
                        items(CATEGORIAS_MENU_WEB) { categoriaItem ->
                            val seleccionada = estado.categoria.equals(categoriaItem, ignoreCase = true)
                            FilterChip(
                                selected = seleccionada,
                                onClick = { onCategoriaChange(categoriaItem) },
                                label = { Text(categoriaItem) },
                                colors = FilterChipDefaults.filterChipColors(
                                    selectedContainerColor = AzulChipCategoria,
                                    selectedLabelColor = Color.White
                                )
                            )
                        }
                    }

                    CampoFormularioPlatillo(
                        valor = estado.categoria,
                        onValorChange = onCategoriaChange,
                        etiqueta = "Categoría *",
                        errorMensaje = estado.errorCategoria,
                        keyboardType = KeyboardType.Text
                    )

                    CampoFormularioPlatillo(
                        valor = estado.precioTexto,
                        onValorChange = onPrecioChange,
                        etiqueta = "Precio (MXN) *",
                        errorMensaje = estado.errorPrecio,
                        keyboardType = KeyboardType.Decimal
                    )

                    CampoFormularioPlatillo(
                        valor = estado.descripcion,
                        onValorChange = onDescripcionChange,
                        etiqueta = "Descripción *",
                        errorMensaje = estado.errorDescripcion,
                        keyboardType = KeyboardType.Text,
                        singleLine = false,
                        minLines = 3
                    )

                    Spacer(modifier = Modifier.height(8.dp))

                    Button(
                        onClick = onGuardarClick,
                        colors = ButtonDefaults.buttonColors(
                            containerColor = TurquesaMenu,
                            contentColor = Color.White
                        ),
                        shape = RoundedCornerShape(10.dp),
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(50.dp)
                    ) {
                        Text(
                            text = if (estado.esEdicion) "Guardar cambios" else "Registrar platillo",
                            fontWeight = FontWeight.Bold
                        )
                    }

                    OutlinedButton(
                        onClick = onNavegarAtras,
                        shape = RoundedCornerShape(10.dp),
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(46.dp)
                    ) {
                        Text(
                            text = "Cancelar",
                            color = TextoOscuro,
                            fontWeight = FontWeight.SemiBold
                        )
                    }
                }
            }
        }
    }
}