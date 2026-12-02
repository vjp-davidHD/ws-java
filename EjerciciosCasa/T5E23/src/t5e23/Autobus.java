/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package t5e23;

/**
 *
 * @author David
 */
public class Autobus extends Vehiculo {
    private int numeroPlazas;
    
    public Autobus(){
        super();
        numeroPlazas = 0;
    }
    
    public Autobus(Vehiculo v, int numeroPlazas){
        super(v.getMaticula(),
                v.getModelo(),
                v.getPotenciaCV());
        this.numeroPlazas = numeroPlazas;
    }
    
    public void setNumeroPlazas(int numeroPlazas){
        this.numeroPlazas = numeroPlazas;
    }
    
    public int getNumeroPlazas(){
        return numeroPlazas;
    }
    
    public void mostrarAutobus(){
        super.mostrarVehiculo();
        System.out.println("Numero de plazas: " + numeroPlazas);
    }
    
}
