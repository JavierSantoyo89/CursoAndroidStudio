package dev.javiersantoyo.firsttest.sintaxis

fun main(){
    var friends = listOf<String>("Jose", "Maria", "Andrea")
    var index = 0
    while (index < friends.size){
        println("Hola ${friends[index]}")
        index++
    }
}