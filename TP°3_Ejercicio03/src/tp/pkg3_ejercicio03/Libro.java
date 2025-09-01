/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tp.pkg3_ejercicio03;

public class Libro {
    private String titulo;
    private String autor;
    private int anioPublicacion;
    
    public String getTitulo() {
        return titulo;
    }
    
    public String getAutor() {
        return autor;
    }
    
    public int getAnioPublicacion() {
        return anioPublicacion;
    }
    
    public void setTitulo( String nuevoTitulo ) {
        titulo = nuevoTitulo;
    }
    
    public void setAutor( String nuevoAutor ) {
        autor = nuevoAutor;
    }
    
    public void setAnioPublicacion( int nuevoAnioPublicacion ) {
        if( nuevoAnioPublicacion >= 0 ) {
            anioPublicacion = nuevoAnioPublicacion;
        }
    }
    
}
