/*
* Cristtell Jerenmy Paz Perdomo
 * */
package com.example.ejerciciosexposiciongrupo3

fun main (){
    val dia = DiaSemana()
    println("Ingrese un numero del 1 al 7 para determinar el dia de la semana: ")

    val numero = readLine()!!.toInt()

    val resultado = dia.obtenerDia(numero)
    println(resultado)
}