package com.example.demo

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun LoginCyberpunkScreen() {
    var username by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var passwordVisibility by remember { mutableStateOf(false) }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.Black)
    ) {
        // Sfondo cyberpunk con linee e griglia
        CyberpunkBackground()

        Column(
            modifier = Modifier
                .fillMaxWidth()
                .wrapContentHeight()
                .align(Alignment.Center)
                .padding(horizontal = 24.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Text(
                text = "CYBERPUNK LOGIN",
                color = Color(0xFF00FF00), // Verde neon
                fontSize = 28.sp,
                fontWeight = FontWeight.Bold,
                fontFamily = FontFamily.Monospace,
                modifier = Modifier
                    .padding(bottom = 32.dp)
            )

            OutlinedTextField(
                value = username,
                onValueChange = { username = it },
                label = {
                    Text(
                        text = "USERNAME",
                        color = Color(0xFF00FFFF)
                    )
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = 16.dp),
                shape = RoundedCornerShape(8.dp),
                colors = OutlinedTextFieldDefaults.colors(
                    focusedBorderColor = Color(0xFF00FFFF), // Ciano neon
                    unfocusedBorderColor = Color(0xFF4A4A4A),
                    focusedLabelColor = Color(0xFF00FFFF),
                    unfocusedLabelColor = Color.Gray,
                    cursorColor = Color(0xFF00FFFF)
                ),
                textStyle = TextStyle(
                    color = Color(0xFF00FF00),
                    fontFamily = FontFamily.Monospace
                ),
                singleLine = true
            )

            OutlinedTextField(
                value = password,
                onValueChange = { password = it },
                label = {
                    Text(
                        text = "PASSWORD",
                        color = Color(0xFF00FFFF)
                    )
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = 24.dp),
                shape = RoundedCornerShape(8.dp),
                colors = OutlinedTextFieldDefaults.colors(
                    focusedBorderColor = Color(0xFF00FFFF),
                    unfocusedBorderColor = Color(0xFF4A4A4A),
                    focusedLabelColor = Color(0xFF00FFFF),
                    unfocusedLabelColor = Color.Gray,
                    cursorColor = Color(0xFF00FFFF)
                ),
                visualTransformation = if (passwordVisibility) VisualTransformation.None else PasswordVisualTransformation(),
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password),
                textStyle = TextStyle(
                    color = Color(0xFF00FF00),
                    fontFamily = FontFamily.Monospace
                ),
                singleLine = true
            )

            Button(
                onClick = { /* Azione di login */ },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(56.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color.Transparent,
                    contentColor = Color(0xFF00FF00)
                ),
                shape = RoundedCornerShape(8.dp),
                border = androidx.compose.foundation.BorderStroke(
                    width = 2.dp,
                    color = Color(0xFF00FFFF)
                )
            ) {
                Text(
                    text = "ACCESS SYSTEM",
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold,
                    fontFamily = FontFamily.Monospace
                )
            }

            TextButton(
                onClick = { /* Azione registrazione */ },
                modifier = Modifier.padding(top = 16.dp)
            ) {
                Text(
                    text = "NEW USER? CREATE ACCOUNT",
                    color = Color(0xFF00FFFF),
                    fontSize = 14.sp,
                    fontFamily = FontFamily.Monospace
                )
            }
        }

        // Logo nell'angolo in alto a sinistra
        Text(
            text = "CYBERNET",
            color = Color(0xFFFF00FF),
            fontSize = 18.sp,
            fontWeight = FontWeight.Bold,
            fontFamily = FontFamily.Monospace,
            modifier = Modifier
                .align(Alignment.TopStart)
                .padding(24.dp)
        )
        
        // Elementi decorativi nell'angolo in alto a destra
        Text(
            text = "SECURE ACCESS v2.0",
            color = Color(0xFF0080FF),
            fontSize = 12.sp,
            fontFamily = FontFamily.Monospace,
            modifier = Modifier
                .align(Alignment.TopEnd)
                .padding(24.dp)
        )
    }
}

@Composable
fun CyberpunkBackground() {
    Canvas(
        modifier = Modifier.fillMaxSize()
    ) {
        // Disegna una griglia cyberpunk
        val canvasWidth = size.width
        val canvasHeight = size.height
        val gridSize = 50f

        // Linee verticali
        for (x in 0..(canvasWidth / gridSize).toInt()) {
            drawLine(
                color = Color(0x3000FFFF), // Ciano trasparente
                start = androidx.compose.ui.geometry.Offset(x * gridSize, 0f),
                end = androidx.compose.ui.geometry.Offset(x * gridSize, canvasHeight),
                strokeWidth = 0.5f
            )
        }

        // Linee orizzontali
        for (y in 0..(canvasHeight / gridSize).toInt()) {
            drawLine(
                color = Color(0x3000FFFF),
                start = androidx.compose.ui.geometry.Offset(0f, y * gridSize),
                end = androidx.compose.ui.geometry.Offset(canvasWidth, y * gridSize),
                strokeWidth = 0.5f
            )
        }
        
        // Linee diagonali per effetto reticolare
        val diagonalSpacing = 100f
        for (i in 0..(maxOf(canvasWidth, canvasHeight) / diagonalSpacing).toInt()) {
            drawLine(
                color = Color(0x10FF00FF), // Magenta trasparente
                start = androidx.compose.ui.geometry.Offset(-i * diagonalSpacing, 0f),
                end = androidx.compose.ui.geometry.Offset(canvasWidth - i * diagonalSpacing, canvasHeight),
                strokeWidth = 0.3f
            )
            drawLine(
                color = Color(0x10FF00FF),
                start = androidx.compose.ui.geometry.Offset(i * diagonalSpacing, 0f),
                end = androidx.compose.ui.geometry.Offset(canvasWidth + i * diagonalSpacing, canvasHeight),
                strokeWidth = 0.3f
            )
        }
    }
}

