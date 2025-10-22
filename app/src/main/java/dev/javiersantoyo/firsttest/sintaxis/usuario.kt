package dev.javiersantoyo.firsttest.sintaxis

class usuario(val name:String, val age: Int , private val email:String, private val dni: String, private val friends: MutableList<usuario> = mutableListOf()) {

    fun getEmail(role: String){
        if(role == "admin"){
            println(email)}

    }
    fun getDNI(role: String){
        if(role == "admin"){
                println(dni)
            }
    }
    fun addFriend(friend: usuario){
        friends.add(friend)
    }

    fun getFriends(){
        println("amigos de $name: ")
        friends.forEach { ( println(it.name)) }

    }
}