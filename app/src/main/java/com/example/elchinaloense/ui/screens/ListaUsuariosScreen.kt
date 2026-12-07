package com.example.elchinaloense.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.outlined.Delete
import androidx.compose.material.icons.outlined.Edit
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.elchinaloense.data.local.UsuarioEntity
import com.example.elchinaloense.ui.theme.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ListaUsuariosScreen(
    usuarios: List<UsuarioEntity>,
    usuarioAEliminar: UsuarioEntity?,
    mensajeGeneral: String?,
    onConsumirMensaje: () -> Unit,
    onAgregarUsuarioClick: () -> Unit,
    onEditarUsuarioClick: (Int) -> Unit,
    onSolicitarEliminar: (UsuarioEntity) -> Unit,
    onConfirmarEliminar: () -> Unit,
    onCancelarEliminar: () -> Unit,
    onNavegarAtras: () -> Unit
) {
    val snackbarHostState = remember { SnackbarHostState() }

    LaunchedEffect(mensajeGeneral) {
        if (mensajeGeneral != null) {
            snackbarHostState.showSnackbar(mensajeGeneral)
            onConsumirMensaje()
        }
    }

    if (usuarioAEliminar != null) {
        AlertDialog(
            onDismissRequest = onCancelarEliminar,
            title = { Text("Confirmar eliminación", fontWeight = FontWeight.Bold, color = TextoOscuro) },
            text = {
                Text(
                    "¿Seguro que deseas eliminar al usuario \"${usuarioAEliminar.nombre}\" (${usuarioAEliminar.correo})?",
                    color = TextoSecundario
                )
            },
            confirmButton = {
                Button(
                    onClick = onConfirmarEliminar,
                    colors = ButtonDefaults.buttonColors(containerColor = RojoEliminar, contentColor = Color.White)
                ) {
                    Text("Eliminar", fontWeight = FontWeight.Bold)
                }
            },
            dismissButton = {
                TextButton(onClick = onCancelarEliminar) {
                    Text("Cancelar", color = TextoOscuro)
                }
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
                    Column {
                        Text("Gestión de Usuarios", fontWeight = FontWeight.Bold, color = Color.White)
                        Text(
                            "${usuarios.size} registrados localmente",
                            style = MaterialTheme.typography.labelSmall,
                            color = Color.White.copy(alpha = 0.75f)
                        )
                    }
                },
                navigationIcon = {
                    IconButton(onClick = onNavegarAtras) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Regresar")
                    }
                }
            )
        },
        snackbarHost = { SnackbarHost(hostState = snackbarHostState) },
        floatingActionButton = {
            ExtendedFloatingActionButton(
                onClick = onAgregarUsuarioClick,
                containerColor = NaranjaPromo,
                contentColor = Color.White,
                icon = { Icon(Icons.Default.Add, contentDescription = "Nuevo usuario") },
                text = { Text("Nuevo usuario", fontWeight = FontWeight.Bold) }
            )
        }
    ) { innerPadding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding),
            contentPadding = PaddingValues(start = 16.dp, end = 16.dp, top = 14.dp, bottom = 88.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            if (usuarios.isEmpty()) {
                item {
                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        colors = CardDefaults.cardColors(containerColor = BlancoTarjeta)
                    ) {
                        Column(
                            modifier = Modifier.fillMaxWidth().padding(28.dp),
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {
                            Icon(Icons.Default.Person, contentDescription = null, modifier = Modifier.size(48.dp), tint = TurquesaMenu)
                            Spacer(modifier = Modifier.height(8.dp))
                            Text("No hay usuarios registrados", fontWeight = FontWeight.Bold, color = TextoOscuro)
                            Text("Toca \"Nuevo usuario\" para registrar el primero.", style = MaterialTheme.typography.bodySmall, color = TextoSecundario)
                        }
                    }
                }
            } else {
                items(items = usuarios, key = { it.id }) { usuario ->
                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(14.dp),
                        colors = CardDefaults.cardColors(containerColor = BlancoTarjeta),
                        elevation = CardDefaults.cardElevation(defaultElevation = 3.dp)
                    ) {
                        Column(modifier = Modifier.padding(16.dp)) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Column(modifier = Modifier.weight(1f)) {
                                    Text(usuario.nombre, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold, color = TextoOscuro)
                                    Text(usuario.correo, style = MaterialTheme.typography.bodySmall, color = TextoSecundario)
                                }
                                Surface(
                                    color = AzulChipCategoria.copy(alpha = 0.12f),
                                    shape = RoundedCornerShape(50)
                                ) {
                                    Text(
                                        text = usuario.rol.uppercase(),
                                        style = MaterialTheme.typography.labelSmall,
                                        fontWeight = FontWeight.Bold,
                                        color = AzulChipCategoria,
                                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                                    )
                                }
                            }

                            Spacer(modifier = Modifier.height(12.dp))
                            HorizontalDivider(color = Color(0xFFE2E8F0))
                            Spacer(modifier = Modifier.height(10.dp))

                            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.End) {
                                Button(
                                    onClick = { onEditarUsuarioClick(usuario.id) },
                                    colors = ButtonDefaults.buttonColors(containerColor = AmbarEditar, contentColor = Color.White),
                                    shape = RoundedCornerShape(8.dp),
                                    contentPadding = PaddingValues(horizontal = 14.dp, vertical = 6.dp)
                                ) {
                                    Icon(Icons.Outlined.Edit, contentDescription = null, modifier = Modifier.size(16.dp))
                                    Spacer(modifier = Modifier.width(6.dp))
                                    Text("Editar", fontWeight = FontWeight.Bold)
                                }
                                Spacer(modifier = Modifier.width(8.dp))
                                Button(
                                    onClick = { onSolicitarEliminar(usuario) },
                                    colors = ButtonDefaults.buttonColors(containerColor = RojoEliminar, contentColor = Color.White),
                                    shape = RoundedCornerShape(8.dp),
                                    contentPadding = PaddingValues(horizontal = 14.dp, vertical = 6.dp)
                                ) {
                                    Icon(Icons.Outlined.Delete, contentDescription = null, modifier = Modifier.size(16.dp))
                                    Spacer(modifier = Modifier.width(6.dp))
                                    Text("Eliminar", fontWeight = FontWeight.Bold)
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}