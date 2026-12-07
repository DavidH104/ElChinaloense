package com.example.elchinaloense.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.example.elchinaloense.ui.components.CampoFormularioPlatillo
import com.example.elchinaloense.ui.theme.*
import com.example.elchinaloense.viewmodel.LoginState

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun LoginScreen(
    estado: LoginState,
    onCorreoChange: (String) -> Unit,
    onPasswordChange: (String) -> Unit,
    onIniciarSesionClick: () -> Unit,
    onLoginExitoso: () -> Unit,
    onIrARegistroClick: () -> Unit,
    onEntrarSinCuentaClick: () -> Unit
) {
    LaunchedEffect(estado.loginExitoso) {
        if (estado.loginExitoso) {
            onLoginExitoso()
        }
    }

    Scaffold(
        containerColor = FondoClaroWeb,
        topBar = {
            TopAppBar(
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = AzulMarinoNavbar,
                    titleContentColor = Color.White
                ),
                title = {
                    Text(
                        text = "El Chinaloense Oficial",
                        fontWeight = FontWeight.Bold,
                        color = Color.White
                    )
                }
            )
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(20.dp)
                .verticalScroll(rememberScrollState()),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(containerColor = BlancoTarjeta),
                elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(20.dp),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    Icon(
                        imageVector = Icons.Default.Lock,
                        contentDescription = null,
                        tint = TurquesaMenu,
                        modifier = Modifier.size(44.dp)
                    )

                    Text(
                        text = "Iniciar sesión",
                        style = MaterialTheme.typography.headlineSmall,
                        fontWeight = FontWeight.Bold,
                        color = TextoOscuro
                    )

                    Text(
                        text = "Inicia sesión para gestionar el menú y usuarios localmente",
                        style = MaterialTheme.typography.bodySmall,
                        color = TextoSecundario,
                        textAlign = TextAlign.Center
                    )

                    if (estado.mensajeError != null) {
                        Surface(
                            color = RojoEliminar.copy(alpha = 0.12f),
                            shape = RoundedCornerShape(8.dp),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Text(
                                text = estado.mensajeError,
                                color = RojoEliminar,
                                style = MaterialTheme.typography.bodySmall,
                                fontWeight = FontWeight.SemiBold,
                                modifier = Modifier.padding(10.dp),
                                textAlign = TextAlign.Center
                            )
                        }
                    }

                    CampoFormularioPlatillo(
                        valor = estado.correo,
                        onValorChange = onCorreoChange,
                        etiqueta = "Correo electrónico",
                        errorMensaje = estado.errorCorreo,
                        keyboardType = KeyboardType.Email
                    )

                    OutlinedTextField(
                        value = estado.password,
                        onValueChange = onPasswordChange,
                        label = { Text("Contraseña") },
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

                    Button(
                        onClick = onIniciarSesionClick,
                        colors = ButtonDefaults.buttonColors(
                            containerColor = TurquesaMenu,
                            contentColor = Color.White
                        ),
                        shape = RoundedCornerShape(10.dp),
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(50.dp)
                    ) {
                        Text("Iniciar sesión", fontWeight = FontWeight.Bold)
                    }

                    TextButton(onClick = onIrARegistroClick) {
                        Text(
                            text = "¿No tienes cuenta? Crear cuenta",
                            color = AzulChipCategoria,
                            fontWeight = FontWeight.SemiBold
                        )
                    }

                    HorizontalDivider(color = Color(0xFFE2E8F0))

                    OutlinedButton(
                        onClick = onEntrarSinCuentaClick,
                        shape = RoundedCornerShape(10.dp),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Icon(
                            imageVector = Icons.Default.Person,
                            contentDescription = null,
                            modifier = Modifier.size(18.dp),
                            tint = TextoOscuro
                        )
                        Spacer(modifier = Modifier.width(6.dp))
                        Text("Entrar al menú directamente", color = TextoOscuro)
                    }
                }
            }
        }
    }
}