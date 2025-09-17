package com.example.promedio_calf

 class Agenda{
     private val contactos = mutableListOf<Contacto>()

     fun agregarContacto(nombre: String, telefono: String) {
         contactos.add(Contacto(nombre, telefono))
         println("Cpntacto añadido correctamente.")
     }

     fun mostrarTodosLosContactos() {
         if (contactos.isEmpty()) {
             println("no hay contactos en la agenda.")
         }
         else {
             println("lista de contactos:")
             contactos.forEachIndexed { index, contacto ->
                 println("${index + 1}. Nombre: ${contacto.nombre} - Teléfono: ${contacto.telefono}")
             }
         }
     }
 }