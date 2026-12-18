package com.example.pmdmt3_listadetareas

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.tooling.preview.Preview
import com.example.pmdmt3_listadetareas.ui.theme.PMDMT3ListaDeTareasTheme
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.unit.sp

data class Tarea(
    val id: Int,
    val titulo: String,
    val prioridad: String
)

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        setContent {
            PMDMT3ListaDeTareasTheme {
                ListaDeTareas()
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ListaDeTareas() {

    var nuevaTarea by remember { mutableStateOf("") }
    var siguienteId by remember { mutableStateOf(6) }

    val tareas = remember {
        mutableStateListOf(
            Tarea(1, "Repasar funciones lambda en Kotlin", "Alta"),
            Tarea(2, "Completar práctica de LazyColumn", "Alta"),
            Tarea(3, "Subir proyecto al repositorio de GitHub", "Media"),
            Tarea(4, "Traducir archivo strings.xml", "Baja"),
            Tarea(5, "Probar la app en el emulador", "Media")
        )
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text("Mis Tareas (${tareas.size})")
                }
            )
        }
    ) { innerPadding ->

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(16.dp)
        ) {

            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {

                TextField(
                    value = nuevaTarea,
                    onValueChange = { nuevaTarea = it },
                    label = { Text("Nueva tarea") },
                    modifier = Modifier.weight(1f),
                    singleLine = true
                )

                Button(
                    onClick = {
                        if (nuevaTarea.isNotBlank()) {
                            tareas.add(
                                Tarea(
                                    siguienteId,
                                    nuevaTarea.trim(),
                                    "Media"
                                )
                            )

                            siguienteId++
                            nuevaTarea = ""
                        }
                    }
                ) {
                    Text("Añadir")
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            LazyColumn(
                    verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {

                items(
                    items = tareas,
                    key = { it.id }
                ) { tarea ->

                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        colors = CardDefaults.cardColors(
                            containerColor = when (tarea.prioridad) {
                                "Alta" -> Color(0xFFFDE8E8)
                                "Media" -> Color(0xFFFFF1D6)
                                "Baja" -> Color(0xFFDCFCE7)
                                else -> Color.LightGray
                            }
                        ),
                        elevation = CardDefaults.cardElevation(
                            defaultElevation = 4.dp
                        )
                    ) {

                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(16.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {

                            Column(
                                modifier = Modifier.weight(1f)
                            ) {
                                Text(
                                    text = tarea.titulo,
                                    fontSize = 18.sp,
                                    fontWeight = FontWeight.Bold,
                                    fontFamily = FontFamily.SansSerif,
                                    color = Color(0xFF243B63)
                                )

                                Text(
                                    text = "Prioridad: ${tarea.prioridad}",
                                    fontSize = 14.sp,
                                    fontStyle = FontStyle.Italic,
                                    fontFamily = FontFamily.Serif,
                                    color = when (tarea.prioridad) {
                                        "Alta" -> Color(0xFFB91C1C)
                                        "Media" -> Color(0xFF92400E)
                                        "Baja" -> Color(0xFF166534)
                                        else -> Color.DarkGray
                                    }
                                )
                            }

                            TextButton(
                                onClick = {
                                    tareas.remove(tarea)
                                }
                            ) {
                                Text(
                                    text = "Eliminar",
                                    color = Color(0xFFB91C1C),
                                    fontWeight = FontWeight.Bold,
                                    fontSize = 14.sp
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun ListaDeTareasPreview() {
    PMDMT3ListaDeTareasTheme {
        ListaDeTareas()
    }
}