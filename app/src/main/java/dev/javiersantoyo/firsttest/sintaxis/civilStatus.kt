package dev.javiersantoyo.firsttest.sintaxis

sealed class civilStatus {
    object single : civilStatus()
    object Comprometed : civilStatus()
    object married : civilStatus()
    object divorced : civilStatus()
}