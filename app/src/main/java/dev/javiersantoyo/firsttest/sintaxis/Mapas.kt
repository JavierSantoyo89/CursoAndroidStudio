package dev.javiersantoyo.firsttest.sintaxis

// key and valor = JSON
fun main(){
    val mapOfPokemons = mutableMapOf<String, String>("Pikachu" to "electric", "Charmander" to "fire")
    // Set es cambiado por put en los Maps
    println(mapOfPokemons["Pikachu"]) // buscar por el index o key "Pikachu" y te da el tipo que es
    mapOfPokemons.put("Bulbasaur", "grass") //Old add
    mapOfPokemons["Squirtle"] = "water" //New add
    println(mapOfPokemons)
}