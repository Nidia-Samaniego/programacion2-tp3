/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.Principal;

/**
 *
 * @author Martin
 */
class Estudiante {
    
    String Nombre;
    String Apellido;
    double Calificacion;
    
    void mostrarInfo() {
        System.out.println(Nombre + "" + Apellido + "" + Calificacion);
        }
    double subirCalificacion(double puntos){
        puntos = Calificacion + puntos;
        return puntos;
        }
    
    double bajarCalificacion(double puntos){
        puntos = Calificacion - puntos;
        return puntos;
        }
    
    
}
