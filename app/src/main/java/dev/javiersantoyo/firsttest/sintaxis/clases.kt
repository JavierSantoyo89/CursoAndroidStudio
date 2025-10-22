package dev.javiersantoyo.firsttest.sintaxis

fun main(){
    // clase = tipo de dato compleajo que creamos
    val jose = usuario("Jose", 32,"jose@werty.com", "DNI1235454676")
    println(jose.name)
    println(jose.age)
    jose.getEmail("admin")
    jose.getDNI("admin")
    println(jose.getEmail("admin"))
    println(jose.getDNI("admin"))


val javier = usuario("Jose", 32,"javier@werty.com", "DNI1235454676")
println(javier.name)
println(javier.age)
javier.getEmail("admin")
javier.getDNI("admin")
println(javier.getEmail("admin"))
println(javier.getDNI("admin"))

val jeny = usuario("Jeny", 32,"jeny@werty.com", "DNI1235454676")
println(jeny.name)
println(jeny.age)
jeny.getEmail("admin")
jeny.getDNI("admin")
println(jeny.getEmail("admin"))
println(jeny.getDNI("admin"))


    jose.addFriend(jeny)
    jose.addFriend(javier)
    jeny.addFriend(javier)
    jeny.addFriend(jose)
    javier.addFriend(jeny)
    javier.addFriend(jose)

    jose.getFriends()
    jeny.getFriends()
    javier.getFriends()



}
