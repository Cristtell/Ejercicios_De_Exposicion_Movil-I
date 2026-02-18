/*
* Cristtell Jerenmy Paz Perdomo
 * */
package com.example.exposicionejemplos.com.example.exposicionejemplos

class Rectangulo(val base : Double, val altura: Double)
{
    fun CalcularArea() : Double{

        return base * altura
    }
}

fun main()
{
    val rect = Rectangulo(5.0, 10.0)
    println("El area es : ${rect.CalcularArea() + 1}")
}