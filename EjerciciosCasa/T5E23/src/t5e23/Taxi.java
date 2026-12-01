/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package t5e23;

/**
 *
 * @author alumno
 */
public class Taxi extends Vehiculo {
    private int numeroLicencia;
    
    public Taxi(){
        super();
        numeroLicencia = 0;        
    }
    
    public Taxi(String matricula, String modelo, int potencia, int numeroLicencia){
        super(matricula, modelo, potencia);
        this.numeroLicencia = numeroLicencia;
    }
    
    public void setNumeroLicencia(int numeroLicencia){
        this.numeroLicencia = numeroLicencia;
    }
    
    public int getNumeroLicencia(){
        return numeroLicencia;
    }
    
    public void mostrarTaxi(){
        super.mostrarVehiculo();
        System.out.println("numeroLicencia: " + numeroLicencia);
    }
}
