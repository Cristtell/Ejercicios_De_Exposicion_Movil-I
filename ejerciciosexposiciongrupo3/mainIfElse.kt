/*
* Cristtell Jerenmy Paz Perdomo
 * */
package com.example.ejerciciosexposiciongrupo3

fun main(){
    val persona = mayorEdad()
    print("Ingrese su edad")

    val edad = readLine()!!.toInt()

    val resultado = persona.verificarEdad(edad)
    println(resultado)
}