package dev.javiersantoyo.firsttest.sintaxis

fun main(){
    var friend1 = "Jose"
    var friend2 = "Maria"
    var friend3 = "Juan"

    var friends = listOf<String>("Jose", "Maria", "Andrea")
    var ages = listOf<Int>(20,30,40)

    println(friends[0])
    println(ages[0])

    println(friends.first())
    println(friends.last())
    println(friends.size)

    //* Get
    println(friends.get(0))

    //*
    val newFriends = mutableListOf<String>("Jose", "Maria", "Juan")
    newFriends.add("Andrea") // Agregar nuevo nombre
    newFriends.removeAt(0) // Retira del valor del index 0
    newFriends.remove("Maria") // Retira el nombre "Maria"
    println(newFriends)



}