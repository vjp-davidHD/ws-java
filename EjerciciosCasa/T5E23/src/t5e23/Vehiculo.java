/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package t5e23;

/**
 *
 * @author David
 */
public class Vehiculo {
    private String matricula;
    private String modelo;
    private int potenciaCV;
    
    public Vehiculo(){
        matricula = "";
        modelo = "";
        potenciaCV = 0;
    }
    
    public Vehiculo(String matricula, String modelo, int potenciaCV){
        this.matricula = matricula;
        this.modelo = modelo;
        this.potenciaCV = potenciaCV;
    }
    
    public void setMatricula(String matricula){
        this.matricula = matricula;
    }
    
    public String getMaticula(){
        return matricula;
    }
    
    public void setModelo(String modelo){
        this.modelo = modelo;
    }
    
    public String getModelo(){
        return modelo;
    }
    
    public void setPotenciaCV(int potenciaCV){
        this.potenciaCV = potenciaCV;
    }
    
    public int getPotenciaCV(){
        return potenciaCV;
    }
    
    public void mostrarVehiculo(){
        System.out.println("\nMatricula: " + matricula);
        System.out.println("Modelo: " + modelo);
        System.out.println("PotenciaCV: " + potenciaCV);
    }

}
