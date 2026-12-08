package com.example.elchinaloense.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.dp
import com.example.elchinaloense.ui.components.CampoFormularioPlatillo
import com.example.elchinaloense.ui.theme.*
import com.example.elchinaloense.viewmodel.FormularioUsuarioState

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun FormularioUsuarioScreen(
    estado: FormularioUsuarioState,
    esAdminActual: Boolean = false,
    onNombreChange: (String) -> Unit,
    onCorreoChange: (String) -> Unit,
    onPasswordChange: (String) -> Unit,
    onRolChange: (String) -> Unit,
    onGuardarClick: () -> Unit,
    onGuardadoCompletado: () -> Unit,
    onNavegarAtras: () -> Unit
) {
    val snackbarHostState = remember { SnackbarHostState() }

    // Si no es un admin quien crea la cuenta, aseguramos que el rol siempre sea "cliente"
    LaunchedEffect(esAdminActual) {
        if (!esAdminActual && !estado.rol.equals("cliente", ignoreCase = true)) {
            onRolChange("cliente")
        }
    }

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
                        text = when {
                            estado.esEdicion -> "Editar usuario"
                            esAdminActual -> "Registrar usuario (Admin)"
                            else -> "Crear cuenta"
                        },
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
                        text = when {
                            estado.esEdicion -> "Actualiza los datos del usuario en la base local."
                            esAdminActual -> "Crea una cuenta y asigna sus permisos de acceso."
                            else -> "Crea tu cuenta de cliente para realizar pedidos."
                        },
                        style = MaterialTheme.typography.bodyMedium,
                        color = TextoSecundario
                    )

                    CampoFormularioPlatillo(
                        valor = estado.nombre,
                        onValorChange = onNombreChange,
                        etiqueta = "Nombre completo *",
                        errorMensaje = estado.errorNombre,
                        keyboardType = KeyboardType.Text
                    )

                    CampoFormularioPlatillo(
                        valor = estado.correo,
                        onValorChange = onCorreoChange,
                        etiqueta = "Correo electrónico *",
                        errorMensaje = estado.errorCorreo,
                        keyboardType = KeyboardType.Email
                    )

                    OutlinedTextField(
                        value = estado.password,
                        onValueChange = onPasswordChange,
                        label = { Text("Contraseña *") },
                        isError = estado.errorPassword != null,
                        singleLine = true,
                        visualTransformation = PasswordVisualTransformation(),
                        modifier = Modifier.fillMaxWidth(),
                        supportingText = {
                            if (estado.errorPassword != null) {
                                Text(
                                    text = estado.errorPassword,
                                    color = MaterialTheme.colorScheme.error,
                                    style = MaterialTheme.typography.bodySmall
                                )
                            }
                        }
                    )

                    if (esAdminActual) {
                        Text(
                            text = "Rol del usuario:",
                            style = MaterialTheme.typography.labelMedium,
                            fontWeight = FontWeight.SemiBold,
                            color = TextoOscuro
                        )

                        Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                            listOf("cliente", "admin").forEach { rolOpcion ->
                                FilterChip(
                                    selected = estado.rol.equals(rolOpcion, ignoreCase = true),
                                    onClick = { onRolChange(rolOpcion) },
                                    label = { Text(rolOpcion.replaceFirstChar { it.uppercase() }) },
                                    colors = FilterChipDefaults.filterChipColors(
                                        selectedContainerColor = AzulChipCategoria,
                                        selectedLabelColor = Color.White
                                    )
                                )
                            }
                        }
                    }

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
                            text = if (estado.esEdicion) "Guardar cambios" else "Crear cuenta",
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
                        Text("Cancelar", color = TextoOscuro, fontWeight = FontWeight.SemiBold)
                    }
                }
            }
        }
    }
}