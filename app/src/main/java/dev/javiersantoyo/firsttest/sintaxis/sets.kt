package dev.javiersantoyo.firsttest.sintaxis

fun main (){
    val listOfPokemons = mutableListOf<String>("Pikachu","Charmander", "Squirtle")
    listOfPokemons.add("Bulbasaur")
    listOfPokemons.add("Mew")
    listOfPokemons.add("Mewtwo")
    println(listOfPokemons)

    // para evitar que valores se repitan dentro de la list no ordenados, NO indexados

    val setOfPokemons = mutableSetOf<String>("Pikachu","Charmander", "Squirtle")
    setOfPokemons.add("Bulbasaur")
    setOfPokemons.add("Mew")
    setOfPokemons.add("Mewtwo")
    setOfPokemons.add("Mewtwo")
    println(listOfPokemons)
}