/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.Principal;

/**
 *
 * @author Martin
 */
class Mascotas {
    
    String Nombre;
    String Especie;
    int Edad;
    
    void mostrarInfo() {
        System.out.println(Nombre + "" + Especie + "" + Edad);
        }
    
    int cumplirAnios(int anios ){
        anios += Edad;
        return anios;
        }
    
    
}
