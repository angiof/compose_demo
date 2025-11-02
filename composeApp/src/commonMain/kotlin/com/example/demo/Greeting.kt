package com.example.demo

import androidx.compose.runtime.Composable

class Greeting {
    private val platform = getPlatform()

    fun greet(): String {
        return "Hello, ${platform.name}!"
    }


    @Composable
    fun StatiTest(){

    }
}