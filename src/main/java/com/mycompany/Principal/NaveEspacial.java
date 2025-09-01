/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.Principal;

/**
 *
 * @author Martin
 */
class NaveEspacial {
    
    private String nombre;
    private int combustible;
    private final int MAX_COMBUSTIBLE = 100;

  
    public NaveEspacial(String nombre, int combustibleInicial) {
        this.nombre = nombre;
        if (combustibleInicial <= MAX_COMBUSTIBLE && combustibleInicial >= 0) {
            this.combustible = combustibleInicial;
        } else {
            this.combustible = 0;
            System.out.println("Combustible inicial inválido, se asignó 0.");
        }
    }

    
    public void despegar() {
        System.out.println(nombre + " está despegando...");
    }

    
    public void avanzar(int distancia) {
        if (distancia <= 0) {
            System.out.println("Distancia inválida para avanzar.");
            return;
        }

        if (combustible >= distancia) {
            combustible -= distancia;
            System.out.println(nombre + " avanzó " + distancia + " unidades.");
        } else {
            System.out.println("No hay suficiente combustible para avanzar " + distancia + " unidades.");
        }
    }

  
    public void recargarCombustible(int cantidad) {
        if (cantidad <= 0) {
            System.out.println("Cantidad de recarga inválida.");
            return;
        }

        if (combustible + cantidad > MAX_COMBUSTIBLE) {
            System.out.println("No se puede recargar tanto combustible. Se ajustará al máximo.");
            combustible = MAX_COMBUSTIBLE;
        } else {
            combustible += cantidad;
            System.out.println("Se recargaron " + cantidad + " unidades de combustible.");
        }
    }

  
    public void mostrarEstado() {
        System.out.println("Nave: " + nombre);
        System.out.println("Combustible actual: " + combustible + "/" + MAX_COMBUSTIBLE);
        System.out.println("---------------------------");
    }
}
