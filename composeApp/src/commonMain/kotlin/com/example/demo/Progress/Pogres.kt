package com.example.demo.Progress

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.wrapContentSize
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import demo.composeapp.generated.resources.Res
import demo.composeapp.generated.resources.compose_multiplatform
import org.jetbrains.compose.resources.painterResource


@Composable
fun Progress() {

    Box(Modifier.fillMaxSize()) {


        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(Color.Gray),
            horizontalAlignment = androidx.compose.ui.Alignment.CenterHorizontally,
            verticalArrangement = androidx.compose.foundation.layout.Arrangement.Center
        ) {


            Text(text = "Progress", modifier = Modifier.padding(bottom = 16.dp, top = 16.dp))

            LinearProgressIndicator(color = Color.Red, modifier = Modifier.padding(16.dp))
            CircularProgressIndicator(modifier = Modifier.padding(16.dp))

        }


        Text(text = "Row DDD", modifier = Modifier.padding(bottom = 16.dp, top = 16.dp).align(Alignment.TopStart))


        LinearProgressIndicator(color = Color.Red, modifier = Modifier.padding(16.dp).align(Alignment.TopEnd))
        CircularProgressIndicator(
            modifier = Modifier
                .padding(16.dp)

                .align(Alignment.TopEnd),
            strokeWidth = 30.dp
        )

        Swiths()

    }


}


@Composable
fun Swiths() {
    var statis = remember { mutableStateOf(false) }

    Switch(
        checked = statis.value,
        onCheckedChange = { statis.value = it },
        colors = androidx.compose.material3.SwitchDefaults.colors(
            checkedThumbColor = Color.Red,
            checkedTrackColor = Color.Yellow,
            uncheckedThumbColor = Color.Green,
            uncheckedTrackColor = Color.Blue,
        )
    )

}