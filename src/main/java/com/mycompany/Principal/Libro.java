/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.Principal;

/**
 *
 * @author Martin
 */
class Libro {
    
    private String titulo;
    private String autor;
    private int añoPublicacion;
    
    
    public Libro(String titulo, String autor, int añoPublicacion) {
        this.titulo = titulo;
        this.autor = autor;
        setAñoPublicacion(añoPublicacion);
    }
    
    public String getTitulo() {
        return titulo;
    }
    
    public String getAutor() {
        return autor;
    }
    
    public int getAñoPublicacion() {
        return añoPublicacion;
    }
    
    public void setAñoPublicacion(int añoPublicacion) {
        
        int añoActual = java.time.Year.now().getValue();
        if (añoPublicacion > 0 && añoPublicacion <= añoActual) {
            this.añoPublicacion = añoPublicacion;
        } else {
            System.out.println("Año de publicación inválido: " + añoPublicacion);
            
        }
    }

    
    public void mostrarInfo() {
        System.out.println("Título: " + titulo);
        System.out.println("Autor: " + autor);
        System.out.println("Año de publicación: " + añoPublicacion);
    
    
  }
    
}
