/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package tp.pkg3_ejercicio03;

public class TP3_Ejercicio03 {

    public static void main(String[] args) {
        Libro libro1 = new Libro();
        
        libro1.setTitulo("Secret Wars");
        libro1.setAutor("Stan Lee");
        libro1.setAnioPublicacion(-459);
        String nombre = libro1.getTitulo();
        String nombreAutor = libro1.getAutor();
        int anioPublicacionErroneo = libro1.getAnioPublicacion();
        System.out.println("El nombre del libro es " + nombre + ", el autor fue " + nombreAutor + " y la fecha de publicacion fue en el " + anioPublicacionErroneo);
        
        libro1.setAnioPublicacion(1972);
        int anioPublicacionCorrecto = libro1.getAnioPublicacion();
        System.out.println("El nombre del libro es " + nombre + ", el autor fue " + nombreAutor + " y la fecha de publicacion fue en el " + anioPublicacionCorrecto);
    }
    
}
