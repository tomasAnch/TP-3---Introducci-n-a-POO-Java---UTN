/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tp.pkg3_ejercicio04;

public class Gallina {
    
    public int idGallina;
    public int edad;
    public int huevosPuestos;
    
    public void ponerHuevo() {
        huevosPuestos++;
    }
    
    public void envejecer() {
        edad++;
    }
    
    public void mostrarEstado() {
        System.out.println("La gallina numero " + idGallina + " puso " + huevosPuestos + " huevos, y tiene " + edad + " anios");
    }
}
