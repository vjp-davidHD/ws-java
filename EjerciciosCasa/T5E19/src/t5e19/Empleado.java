/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package t5e19;

/**
 *
 * @author David
 */
public class Empleado {
    private String nombre;
    private int horas;
    private int tarifa;
    
    public Empleado(){
        nombre = "";
        horas = 0;
        tarifa = 0;
    }
    
    public Empleado(String nombre, int horas, int tarifa){
        this.nombre = nombre;
        this.horas = horas;
        this.tarifa = tarifa;
    }
    
    public void setNombre(String nombre){
        this.nombre = nombre;
    }
    
    public String getNombre(){
        return nombre;
    }
    
    public void setHoras(int horas){
        this.horas = horas;
    }
    
    public int getHoras(){
        return horas;
    }
    
    public void setTarifa(int tarifa){
        this.tarifa = tarifa;
    }
    
    public int getTarifa(){
        return tarifa;
    }
    
    public int calcularSueldo(){
        int sueldo;
        int menos40 = horas;
        int mas40 = 0;
        
        if(menos40 > 40){
            menos40 = 40;
            mas40 = horas - 40;
        }
        
        sueldo = (int)(menos40 * tarifa) + ((mas40 * tarifa)/2);
        return sueldo;
    }
    
    public void mostrarValores(){
        System.out.println("\nNombre: " + nombre);
        System.out.println("Horas: " + horas);
        System.out.println("Tarifa: " + tarifa);
        System.out.println("Sueldo Bruto: " + calcularSueldo());
    }
    
}
