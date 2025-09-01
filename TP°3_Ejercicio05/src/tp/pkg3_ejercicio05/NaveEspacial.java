/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tp.pkg3_ejercicio05;

public class NaveEspacial {
    public String nombre;
    public double combustible;
    private final int LIMITE_COMBUSTIBLE = 200;
    
    public void despegar() {
        System.out.println("Despegando!");
    }
    
    public void avanzar(int distancia) {
        if ( combustible >= distancia ) {
            combustible -= distancia;
            System.out.println("La nave avanzó " + distancia + " unidades.");
        } else {
            System.out.println("No hay suficiente combustible para avanzar " + distancia + " unidades.");
        }
    }
    
    public void recargarCombustible( int cantidad ) {
        if ( cantidad + combustible <= LIMITE_COMBUSTIBLE ) {
            combustible += cantidad;
            System.out.println("Se recargaron " + cantidad + " unidades de combustible");
        } else {
            System.out.println("Se supera el limite al recargar, ingrese menos cantidad");
        }
    }
    
    public void mostrarEstado() {
        System.out.println("La nave " + nombre + " pudo avanzar con " + combustible + " unidades de combustible");
    }

}
