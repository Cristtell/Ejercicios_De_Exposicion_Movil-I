/*
* Cristtell Jerenmy Paz Perdomo
 * */
package com.example.exposicionejemplos.com.example.exposicionejemplos

fun main() {
    println("Ingrese el numero 1: ")
    val numero1:Int = readln().toInt()
    println("Ingrese el numero 2: ")
    val numero2:Int = readln().toInt()

    println("La suma es: ${suma(numero1,numero2)}")
    println("La resta es: ${resta(numero1,numero2)}")
    println("La multiplicacion es: ${multiplicacion(numero1, numero2)}")
    println("La division es: ${division(numero1, numero2)}")
}

fun suma(valor1:Int, valor2:Int) :Int {
    //println("La suma es: ${valor1+valor2}")
    return valor1+valor2
}

fun resta(valor1:Int, valor2:Int):Int {
    return valor1-valor2
}

fun multiplicacion(valor1:Int, valor2:Int):Int {
    return valor1*valor2
}

fun division(valor1:Int, valor2:Int):Int {
    return valor1/valor2
}

