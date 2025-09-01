/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package tp.pkg3_ejercicio05;

public class TP3_Ejercicio05 {

    public static void main(String[] args) {
        NaveEspacial nave = new NaveEspacial();
        nave.nombre = "Comando Estelar";
        nave.combustible = 50;
        
        nave.avanzar(60);
        nave.recargarCombustible(170);
        nave.recargarCombustible(120);
        nave.mostrarEstado();
    }
    
}
