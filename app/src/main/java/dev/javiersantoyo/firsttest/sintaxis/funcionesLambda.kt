package dev.javiersantoyo.firsttest.sintaxis

fun main(){
    //* val friends = listOf<String>("Ross","Monica","Joey")

    //*friends.forEach {
        //*    println(it)
        //*}

    //*friends.forEach {name ->
        //*    println(name)
        //*}*
    //*

    myLambda("Javier", {println(it)})
}
//Unit no regresa nada.
// int Regresa un integer
fun myLambda(name: String, saludar: (name:String) -> Unit){
println("Esto es una funcion lambda")
    saludar("$name Santoyo")
}
