/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package tp.pkg3_ejercicio04;

public class TP3_Ejercicio04 {

    public static void main(String[] args) {
        Gallina ga1 = new Gallina();
                
        ga1.idGallina = 28;
        ga1.huevosPuestos = 482;
        ga1.edad = 2;
        ga1.ponerHuevo();
        ga1.ponerHuevo();
        ga1.ponerHuevo();
        ga1.ponerHuevo();
        ga1.ponerHuevo();
        ga1.ponerHuevo();
        ga1.envejecer();
        ga1.mostrarEstado();
        
        Gallina ga2 = new Gallina();
        
        ga2.idGallina = 71;
        ga2.huevosPuestos = 218;
        ga2.edad = 1;
        ga2.ponerHuevo();
        ga2.ponerHuevo();
        ga2.ponerHuevo();
        ga2.ponerHuevo();
        ga2.ponerHuevo();
        ga2.ponerHuevo();
        ga2.envejecer();
        ga2.mostrarEstado();
    }
    
}
