package com.example.myapplication

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.magnifier
import androidx.compose.material3.Button
import androidx.compose.material3.Checkbox
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.LocalContentColor
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalDrawerSheet
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.RadioButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Slider
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ModifierLocalBeyondBoundsLayout
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MaterialTheme {
                PantallaRegistro()
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PantallaRegistro() {
    var nombre by remember { mutableStateOf("") }
    var direccion by remember { mutableStateOf("") }
    var telefono by remember { mutableStateOf("") }
    var genero by remember { mutableStateOf("") }
    var resultado by remember { mutableStateOf("") }
    var correo by remember { mutableStateOf("") }
    var pais by remember { mutableStateOf("") }
    var expanded by remember { mutableStateOf(false) }
    var aceptarTerminos by remember { mutableStateOf(false) }
    var notificaciones by remember { mutableStateOf(false) }
    var nivelExperiencia by remember { mutableStateOf(0f) }

    Scaffold(
        modifier = Modifier.fillMaxSize(),
        topBar = {
            TopAppBar(
                title = { Text("Registro de Usuario") }
            )
        },
        floatingActionButton = {
            FloatingActionButton(
                onClick = { println("Diligencie el formulario") }
            ) {
                Text("Info")
            }
        }
    ) { innerPadding ->
        FormularioContenido(
            innerPadding = innerPadding,
            nombre = nombre,
            direccion = direccion,
            telefono = telefono,
            genero = genero,
            resultado = resultado,
            correo = correo,
            pais = pais,
            expanded = expanded,
            aceptarTerminos = aceptarTerminos,
            notificaciones = notificaciones,
            nivelExperiencia = nivelExperiencia,

            onNombreChange = { nombre = it },
            onDireccionChange = { direccion = it },
            onTelefonoChange = { telefono = it },
            onGeneroChange = { genero = it },
            onCorreoChange = { correo = it },
            onPaisChange = { pais = it },
            onExpandedChange = { expanded = it },
            onAceptarTerminosChange = { aceptarTerminos = it },
            onNotificacionesChange = { notificaciones = it },
            onNivelExperienciaChange = { nivelExperiencia = it },
            onRegistrar = {
                if (nombre.isBlank()||direccion.isBlank()||telefono.isBlank()||genero.isBlank()) {
                    resultado="Debe diligenciar todos los campos obligatorios"
                }else {
                    resultado = """
Nombre: $nombre
Dirección: $direccion
Teléfono: $telefono
Género: $genero
""".trimIndent()
                }
            },
            onLimpiar = {
                nombre = ""
                direccion = ""
                telefono = ""
                genero = ""
                resultado = ""

                correo = ""
                pais = "Seleccione país"
                expanded = false
                aceptarTerminos = false
                notificaciones = false
                nivelExperiencia = 0f
            }
        )
    }
}

@Composable
fun FormularioContenido(
    innerPadding: PaddingValues,
    nombre: String,
    direccion: String,
    telefono: String,
    genero: String,
    resultado: String,
    correo: String,
    pais: String,
    expanded: Boolean,
    aceptarTerminos: Boolean,
    notificaciones: Boolean,
    nivelExperiencia: Float,
    onNombreChange: (String) -> Unit,
    onDireccionChange: (String) -> Unit,
    onTelefonoChange: (String) -> Unit,
    onGeneroChange: (String) -> Unit,
    onCorreoChange: (String) -> Unit,
    onPaisChange: (String) -> Unit,
    onExpandedChange: (Boolean) -> Unit,
    onAceptarTerminosChange: (Boolean) -> Unit,
    onNotificacionesChange: (Boolean) -> Unit,
    onNivelExperienciaChange: (Float) -> Unit,
    onRegistrar: () -> Unit,
    onLimpiar: () -> Unit
) {
    Column(
        modifier = Modifier
            .padding(innerPadding)
            .padding(16.dp)
            .fillMaxSize()
    ) {
        Text(
            text = "Formulario de Registro",
            fontSize = 22.sp,
            fontWeight = FontWeight.Bold
        )
        Spacer(modifier = Modifier.height(16.dp))

        CampoTexto("Nombre", nombre, onNombreChange)
        Spacer(modifier = Modifier.height(8.dp))

        CampoTexto("Dirección", direccion, onDireccionChange)
        Spacer(modifier = Modifier.height(8.dp))

        CampoTexto("Teléfono", telefono, onTelefonoChange)
        Spacer(modifier = Modifier.height(16.dp))

        GeneroSelector(genero, onGeneroChange)
        Spacer(modifier = Modifier.height(16.dp))

        PaisSelector(
            pais = pais,
            expanded = expanded,
            onPaisChange = onPaisChange,
            onExpandedChange = onExpandedChange
        )
        Spacer(modifier = Modifier.height(16.dp))

        BotonesFormulario(onRegistrar, onLimpiar)
        Spacer(modifier = Modifier.height(16.dp))

        Spacer(modifier = Modifier.height(8.dp))
        TerminosCheckbox(
            aceptarTerminos = aceptarTerminos,
            onAceptarTerminosChange = onAceptarTerminosChange
        )

        Spacer(modifier = Modifier.height(8.dp))
        NotificacioneSwitch(
            notificaciones = notificaciones,
            onNotificacionesChange = onNotificacionesChange
        )

        Spacer(modifier = Modifier.height(8.dp))
        NivelExperienciaSlider(
            nivelExperiencia = nivelExperiencia,
            onNivelExperienciaChange = onNivelExperienciaChange
        )

        Text(text = resultado)
    }
}
@Composable
fun PaisSelector(
    pais: String,
    expanded: Boolean,
    onPaisChange: (String) -> Unit,
    onExpandedChange: (Boolean) -> Unit
) {
    Box{
        OutlinedTextField(
            value = pais,
            onValueChange = {},
            label = { Text("País") },
            modifier = Modifier.fillMaxWidth(),
            readOnly = true,
            enabled = false,
            colors = OutlinedTextFieldDefaults.colors(
                disabledTextColor = LocalContentColor.current,
                disabledBorderColor = MaterialTheme.colorScheme.outline,
                disabledLabelColor = MaterialTheme.colorScheme.onSurfaceVariant
            )
        )

        Box(
            modifier = Modifier
                .matchParentSize()
                .clickable{onExpandedChange(true)}
        )

        DropdownMenu(
            expanded = expanded,
            onDismissRequest = { onExpandedChange(false) }
        ) {
            listOf("Colombia", "México", "Argentina", "Chile").forEach {
                opcion ->
                DropdownMenuItem(
                    text = { Text(opcion)},
                    onClick = {
                        onPaisChange(opcion)
                        onExpandedChange(false)
                    }
                )
            }
        }
    }
}

@Composable
fun NivelExperienciaSlider(nivelExperiencia: Float, onNivelExperienciaChange: (Float) -> Unit) {
    Column {
        Text("Nivel de experiencia: ${nivelExperiencia.toInt()}")

        Slider(
            value = nivelExperiencia,
            onValueChange = {onNivelExperienciaChange(it)},
            valueRange = 0f..10f
        )
    }
}

@Composable
fun NotificacioneSwitch(notificaciones: Boolean, onNotificacionesChange: (Boolean) -> Unit) {
    Row(verticalAlignment = Alignment.CenterVertically) {
        Text("Recibir notificaciones")
        Spacer(modifier = Modifier.width(8.dp))
        Switch(
            checked = notificaciones,
            onCheckedChange = { onNotificacionesChange(it)}
        )
    }
}

@Composable
fun TerminosCheckbox(aceptarTerminos: Boolean, onAceptarTerminosChange: (Boolean) -> Unit) {
    Row(verticalAlignment = Alignment.CenterVertically) {
        Checkbox(
            checked = aceptarTerminos,
            onCheckedChange = {onAceptarTerminosChange}
        )

        Text("Aceptar términos y condiciones")
    }
}

@Composable
fun GeneroSelector(
    genero: String,
    onGeneroChange: (String) -> Unit
) {
    Row(verticalAlignment = Alignment.CenterVertically) {
        RadioButton(
            selected = genero == "M",
            onClick = { onGeneroChange("M") }
        )
        Text("Masculino")
        Spacer(modifier = Modifier.width(16.dp))
        RadioButton(
            selected = genero == "F",
            onClick = { onGeneroChange("F") }
        )
        Text("Femenino")
    }
}

@Composable
fun BotonesFormulario(
    onRegistrar: () -> Unit,
    onLimpiar: () -> Unit
) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Button(onClick = onRegistrar) {
            Text("Registrar")
        }
        Button(onClick = onLimpiar) {
            Text("Limpiar")
        }
    }
}

@Composable
fun CampoTexto(
    label: String,
    valor: String,
    onValueChange: (String) -> Unit
) {
    OutlinedTextField(
        value = valor,
        onValueChange = onValueChange,
        label = { Text(label) },
        modifier = Modifier.fillMaxWidth()
    )
}