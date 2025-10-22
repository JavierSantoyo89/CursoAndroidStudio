package dev.javiersantoyo.firsttest.sintaxis

fun main(){
val javier = person("Javier","Santoyo", civilStatus.single)
val andrea = person("Andrea","Abrego", civilStatus.married)
val pedro = person("Pedro","Perez",civilStatus.single)

    if (javier.civilStatus == pedro.civilStatus){
        println("Son iguales")
    }else{
        println("No son iguales")

    }
println(andrea)
}