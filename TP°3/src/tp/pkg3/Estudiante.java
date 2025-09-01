/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tp.pkg3;

/**
 *
 * @author tomas
 */
public class Estudiante {
    
    private String nombre = "Tomas";
    private String apellido = "Anchorena";
    private String curso = "Programacion";
    private double calificacion = 7;
    
    public void mostrarInfo() {
        System.out.println("El nombre del estudiante es " + nombre + " " + apellido + ", cursa " + curso + " y su calificacion es " + calificacion);
    }
     
    public void subirCalificacion(double puntos) {
        calificacion += puntos;
    }
    
    public void bajarCalificacion(double puntos) {
        calificacion -= puntos;
    }
    
}
