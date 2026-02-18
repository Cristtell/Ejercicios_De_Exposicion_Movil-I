/*
* Cristtell Jerenmy Paz Perdomo
 * */
package com.example.exposicionejemplos.com.example.exposicionejemplos

class Persona(val nombre:String, val edad: Int){

    val mensaje= "Hola mi nombre es " + nombre + " y tengo " + edad + "anios"
}

fun main() {

    val persona = Persona ("Marie", 25)
    println(persona.mensaje)
}