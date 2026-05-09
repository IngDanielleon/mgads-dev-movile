package com.example.myapplication

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ProfileView1() {
    Scaffold(
        topBar = {
            TopAppBar(
                title = { 
                    Box(modifier = Modifier.fillMaxWidth(), contentAlignment = Alignment.Center) {
                        Text(
                            text = "encabezado", 
                            modifier = Modifier
                                .background(Color(0xFF87CEEB)) // Azul celeste
                                .padding(horizontal = 16.dp, vertical = 8.dp)
                        )
                    }
                }
            )
        },
        bottomBar = {
            BottomAppBar {
                Box(modifier = Modifier.fillMaxWidth(), contentAlignment = Alignment.Center) {
                    Text(
                        text = "pie de pagina",
                        modifier = Modifier
                            .background(Color(0xFFFFC0CB)) // Rosado
                            .padding(horizontal = 16.dp, vertical = 8.dp)
                    )
                }
            }
        }
    ) { innerPadding ->
        Box(
            modifier = Modifier
                .padding(innerPadding)
                .fillMaxSize(),
            contentAlignment = Alignment.Center
        ) {
            Row(
                modifier = Modifier
                    .background(Color(0xFF90EE90)) // Verde claro
                    .padding(24.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                Text(
                    text = "item 1",
                    modifier = Modifier
                        .background(Color.Yellow)
                        .padding(16.dp)
                )
                Text(
                    text = "item 2",
                    modifier = Modifier
                        .background(Color(0xFFFFA500)) // Naranja
                        .padding(16.dp)
                )
                Text(
                    text = "item 3",
                    color = Color.White,
                    modifier = Modifier
                        .background(Color(0xFF800080)) // Morado
                        .padding(16.dp)
                )
            }
        }
    }
}

@Composable
fun ProfileView2() {
    val scrollState = rememberScrollState()
    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(scrollState)
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Top
    ) {
        Spacer(modifier = Modifier.height(48.dp))

        // Imagen circular (Avatar)
        Box(
            modifier = Modifier
                .size(120.dp)
                .clip(CircleShape)
                .background(Color.LightGray),
            contentAlignment = Alignment.Center
        ) {
            Icon(
                imageVector = Icons.Default.Person,
                contentDescription = "Avatar",
                modifier = Modifier.size(80.dp),
                tint = Color.Gray
            )
        }

        Spacer(modifier = Modifier.height(16.dp))

        Text(
            text = "Juan Perez",
            fontWeight = FontWeight.Bold,
            fontSize = 24.sp
        )

        Spacer(modifier = Modifier.height(8.dp))

        Text(
            text = "Desarrollador: Android apasionado por la tecnología y el diseño",
            fontSize = 16.sp,
            textAlign = TextAlign.Center
        )

        Spacer(modifier = Modifier.height(24.dp))

        // Contenedor con tres columnas alineadas de manera horizontal (Stats)
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceEvenly
        ) {
            StatItem("150", "post")
            StatItem("2.3k", "seguidores")
            StatItem("980", "likes")
        }

        Spacer(modifier = Modifier.height(24.dp))

        // Botones redondeados alineados horizontalmente
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Button(
                onClick = { },
                modifier = Modifier
                    .weight(1f)
                    .height(48.dp),
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF800080)), // Morado
                shape = RoundedCornerShape(24.dp)
            ) {
                Text("Seguir", color = Color.White)
            }

            OutlinedButton(
                onClick = { },
                modifier = Modifier
                    .weight(1f)
                    .height(48.dp),
                border = BorderStroke(1.dp, Color(0xFF800080)),
                shape = RoundedCornerShape(24.dp),
                colors = ButtonDefaults.outlinedButtonColors(contentColor = Color(0xFF800080))
            ) {
                Text("Mensaje")
            }
        }

        Spacer(modifier = Modifier.height(24.dp))

        // Sección Intereses
        Text(
            text = "Intereses",
            fontWeight = FontWeight.Bold,
            modifier = Modifier.fillMaxWidth(),
            textAlign = TextAlign.Start
        )

        Spacer(modifier = Modifier.height(8.dp))

        // Tags en 3 columnas y 2 filas
        Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                InterestTag("Ciclismo", Modifier.weight(1f))
                InterestTag("Programación", Modifier.weight(1f))
                InterestTag("UI/UX", Modifier.weight(1f))
            }
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                InterestTag("Música", Modifier.weight(1f))
                InterestTag("Viajes", Modifier.weight(1f))
                InterestTag("Gaming", Modifier.weight(1f))
            }
        }

        Spacer(modifier = Modifier.height(24.dp))

        // Sección Proyectos Recientes
        Text(
            text = "Proyectos Recientes",
            fontWeight = FontWeight.Bold,
            modifier = Modifier.fillMaxWidth(),
            textAlign = TextAlign.Start
        )

        Spacer(modifier = Modifier.height(8.dp))

        // Card de proyecto
        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(12.dp),
            colors = CardDefaults.cardColors(containerColor = Color.White),
            elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
        ) {
            Row(modifier = Modifier.height(IntrinsicSize.Min)) {
                // Imagen a la izquierda (30%)
                Box(
                    modifier = Modifier
                        .fillMaxHeight()
                        .weight(0.3f)
                        .background(Color.LightGray),
                    contentAlignment = Alignment.Center
                ) {
                    Text("Img", color = Color.Gray)
                }

                // Contenido a la derecha (70%)
                Column(
                    modifier = Modifier
                        .weight(0.7f)
                        .padding(12.dp)
                ) {
                    Text(text = "app de ciclismo", fontWeight = FontWeight.Bold)
                    Text(
                        text = "Aplicación para rastrear rutas de ciclimo con mapas y estadisticas",
                        fontSize = 12.sp,
                        lineHeight = 16.sp
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    Button(
                        onClick = { },
                        colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF800080)),
                        shape = RoundedCornerShape(16.dp),
                        contentPadding = PaddingValues(horizontal = 16.dp, vertical = 4.dp),
                        modifier = Modifier.height(32.dp)
                    ) {
                        Text("ver más", color = Color.White, fontSize = 12.sp)
                    }
                }
            }
        }
    }
}

@Composable
fun StatItem(count: String, label: String) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Text(text = count, fontWeight = FontWeight.Bold, fontSize = 18.sp)
        Text(text = label, fontSize = 14.sp, color = Color.Gray)
    }
}

@Composable
fun InterestTag(text: String, modifier: Modifier = Modifier) {
    Box(
        modifier = modifier
            .background(Color(0xFFEEEEEE), RoundedCornerShape(16.dp))
            .padding(vertical = 8.dp),
        contentAlignment = Alignment.Center
    ) {
        Text(text = text, fontSize = 12.sp, textAlign = TextAlign.Center)
    }
}

@Preview(showBackground = true)
@Composable
fun ProfileView1Preview() {
    ProfileView1()
}

@Preview(showBackground = true)
@Composable
fun ProfileView2Preview() {
    ProfileView2()
}
