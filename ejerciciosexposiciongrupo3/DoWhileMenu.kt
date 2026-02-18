/*
* Cristtell Jerenmy Paz Perdomo
 * */
package com.example.ejerciciosexposiciongrupo3

class Menu {
    fun mostrarMenu(){
        var option: Int

        do{
            println("---Menu---")
            println("1. Saludar")
            println("2. Salir")

            print("Seeccione: ")

            option = readLine()!!.toInt()

            when (option){
                1 -> println("Hola Usuario")
                2 -> println("Saliendo....")

                else -> println("Opcion Incorrecta")
            }


        } while (option !=2)
    }
}