package dev.javiersantoyo.firsttest.sintaxis

fun main(){
    val name = "Javier Santoyo"
    val age = 15
    val role = "admin"

    when {
        age > 60 -> println("$name es un anciano")
        age > 30 -> println("$name es un adulto")
        age > 18 -> println("$name es un mayor")
        else -> println("$name es un niño")

    }

    when (role){
        "admin" -> println("$name es un administrador")
        "user" -> println("$name es un usuario")
        else -> println("$name es un invitado")

    }
}