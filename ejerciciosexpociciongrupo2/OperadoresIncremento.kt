/*
* Cristtell Jerenmy Paz Perdomo
 * */
package com.example.ejerciciosexpociciongrupo2

fun main(){
    val cont = Contador()

    println("Valor Inicial: ${cont.numero}")
    cont.incrementar()
    println("Valor final: ${cont.numero}")
}
class Contador {
    var numero: Int = 8

    fun incrementar(){
        numero ++
    }
}