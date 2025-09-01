/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tp.pkg3_ejercicio02;

public class Mascota {
    private String nombre = "Felipe";
    private String especie = "Yorkshire";
    private int edad = 13;
    
    public void mostrarInfo() {
        System.out.println("El perro es " + nombre + ", es de raza " + especie + " y tiene " + edad + " anios");
    }
    
    public void cumplirAnios() {
        edad++;
    }
}
