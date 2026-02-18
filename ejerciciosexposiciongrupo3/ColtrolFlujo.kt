/*
* Cristtell Jerenmy Paz Perdomo
 * */
package com.example.ejerciciosexposiciongrupo3

class ControlFlujo {
    fun ejemplo(numero: Int){

        //Retun termina la funcion si el numero es negativo
        if (numero < 0){
            println("Numero ivalido")
            return
        }

        for (i in 1 ..numero) {

            //Continue salta el numero 5
            if (i == 5) {
                println("Se detuvo en el 8")
                break
            }
            println("Numero: $i")
        }
        println("Fin de programa")
    }
}