/*
* Cristtell Jerenmy Paz Perdomo
 * */
package com.example.ejerciciosexposiciongrupo3

class Validador{
    fun iniciarSeccion(){
        val claveCorrecta ="1234"
        var clave = ""

        while (clave != claveCorrecta){
            print("Ingrese la contrasena: ")
            clave = readLine()!!

            if (clave != claveCorrecta){
                println("Contrasena incorrecta")
            }
        }

        println("Acceso permitido")
    }
}