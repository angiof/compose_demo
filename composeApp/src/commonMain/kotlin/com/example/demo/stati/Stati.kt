package com.example.demo.stati

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.input.key.Key.Companion.R
import androidx.compose.ui.unit.dp
import demo.composeapp.generated.resources.Res
import demo.composeapp.generated.resources.compose_multiplatform
import androidx.compose.ui.input.key.Key as ComposeKey


import org.jetbrains.compose.resources.painterResource

//facciamo l'imprpot di by


@Composable
fun Stati1() {

    var counter by rememberSaveable { mutableStateOf(0) }

    Column(
        modifier = Modifier.background(androidx.compose.ui.graphics.Color.Blue).fillMaxSize(),
        horizontalAlignment = androidx.compose.ui.Alignment.CenterHorizontally,
        verticalArrangement = androidx.compose.foundation.layout.Arrangement.Center
    ) {

        Button(onClick = {
            counter += 1
        }) {
            Text("premitimi")

        }

        Text("Counter: $counter")


    }


}


@Composable
fun Stati2() {

    var textInput by remember { mutableStateOf("angelo") }

    Column(
        modifier = Modifier.background(androidx.compose.ui.graphics.Color.Blue).fillMaxSize(),
        horizontalAlignment = androidx.compose.ui.Alignment.CenterHorizontally,
        verticalArrangement = androidx.compose.foundation.layout.Arrangement.Center
    ) {

        TextField(value = textInput, onValueChange = { textInput = it }, label = { Text("inserisci un nome") })

        OutlinedTextField(
            value = textInput,
            onValueChange = { textInput = it },
            label = { Text("inserisci un nome") },
            modifier = Modifier.padding(24.dp)
        )

        OutlinedButton(
            onClick = {},
            modifier = Modifier.padding(24.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = androidx.compose.ui.graphics.Color.Red,
                contentColor = androidx.compose.ui.graphics.Color.White
            )
        ) {
            Text("ciao")
        }


        Image(
            painter = painterResource(Res.drawable.compose_multiplatform),
            contentDescription = null,
            modifier = Modifier.padding(24.dp)
                .clip(androidx.compose.foundation.shape.CircleShape)
                .border(2.dp,
                    androidx.compose.ui.graphics.Color.Red,
                    androidx.compose.foundation.shape.CircleShape)
        )


    }


}


