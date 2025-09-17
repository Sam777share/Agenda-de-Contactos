package com.example.promedio_calf

fun main() {
    val agenda = Agenda()
    var opcion: Int

    do {
        println("\n--- Mi Agenda ---")
        println("1. Añadir nuevo contacto")
        println("2. Mostrar todos los contactos")
        println("3. Buscar contacto")
        println("4. Salir")
        print("Elige una opción: ")

        opcion = readLine()?.toIntOrNull() ?: 0

        when (opcion) {
            1 -> {
                print("Ingresa el nombre: ")
                val nombre = readLine().orEmpty()
                print("Ingresa el telefono: ")
                val telefono = readLine().orEmpty()
                agenda.agregarContacto(nombre, telefono)
            }
            2 -> agenda.mostrarTodosLosContactos()
            3 -> {
                print("Ingresa el nombre: ")
                val nombreBuscado = readLine().orEmpty()
                val contacto = agenda.buscarContacto(nombreBuscado)
                if (contacto != null) {
                    println("se encuentro el contaacto:")
                    println("Nombre: ${contacto.nombre} - Teléfono: ${contacto.telefono}")
                } else {
                    println("No se encontro el contacto.")
                }
            }
            4 -> println("Saliendo")
            else -> println("Oción inválida. Intenta de nuevo.")
        }
    } while (opcion != 4)
}