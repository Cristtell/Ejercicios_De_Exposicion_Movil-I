/*
* Cristtell Jerenmy Paz Perdomo
 * */
package com.example.ejerciciosexposiciongrupo3

fun main(){
    val control = ControlFlujo()
    print("Ingrese un numero: ")

    val numero= readLine()!!.toInt()
    control.ejemplo(numero)
}