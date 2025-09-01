/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package tp.pkg3;

public class Ejercicio01 {

    public static void main(String[] args) {
        Estudiante est1 = new Estudiante();
        
        est1.mostrarInfo();
        
        est1.subirCalificacion(2);
        est1.mostrarInfo();
        
        est1.bajarCalificacion(3);
        est1.mostrarInfo();
    }
    
}
