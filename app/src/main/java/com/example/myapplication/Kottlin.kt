package com.example.myapplication

import kotlin.random.Random

fun main(){
    println("+++++++")
    val name: String = "Daniel";
    val height = 1.85
    val age = 28
    val isLogin = Random.nextBoolean()

    // interpolación
    var message = "Soy $name";
    println(message)

    if(isLogin){
        message = "Autenticado";
        println(message)
    }else{
        message = "No Autenticado";
        println(message)
    }

    when {
        age < 30 -> {
            println("ko")
        }
        age > 30 -> println("ok")
    }

}

