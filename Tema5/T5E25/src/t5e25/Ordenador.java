/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package t5e25;

/**
 *
 * @author David
 */
public class Ordenador {
    //Atributos
    private int cantidadRAM;
    private int capacidadDD;
    private String modeloProcesador;
    private String modeloTG;
    private double precio;
    
    //Constructores
    public Ordenador(){
        cantidadRAM = 0;
        capacidadDD = 0;
        modeloProcesador= "";
        modeloTG = "";
        precio = 0;
    }
    
    public Ordenador(int cantidadRAM, 
                     int capacidadDD, 
                     String modeloProcesador, 
                     String modeloTG, 
                     double precio){
        
        this.cantidadRAM = cantidadRAM;
        this.capacidadDD = capacidadDD;
        this.modeloProcesador = modeloProcesador;
        this.modeloTG = modeloTG;
        this.precio = precio;   
    }
    
    //Getters y Setters
    public void setCantidadRAM (int cantidadRAM){
        this.cantidadRAM = cantidadRAM;
    }
    
    public int getCantidadRAM() {
        return capacidadDD;
    }
    
    public void setCapacidadDD (int capacidadDD) {
        this.capacidadDD = capacidadDD;
    }
    
    public int getCapacidadDD () {
        return capacidadDD;
    }
    
    public void setModeloProcesador (String modeloProcesador) {
        this.modeloProcesador = modeloProcesador;
    }
    
    public String getModeloProcesador () {
        return modeloProcesador;
    }
    
    public void setModeloTG (String modeloTG) {
        this.modeloTG = modeloTG;
    }
    
    public String getModeloTG () {
        return modeloTG;
    }
    
    public void setPrecio (double precio) {
        this.precio = precio;
    }
    
    public double getPrecio () {
        return precio;
    }
    
    //Mostrar resultados
    public void mostrarOrdenador(){
        System.out.println("Cantidad de RAM: " + cantidadRAM);
        System.out.println("Capacidad del disco duro: " + capacidadDD);
        System.out.println("Modelo del procesador: " + modeloProcesador);
        System.out.println("Modelo de la tarjeta gráfica: " + modeloTG);
        System.out.println("Precio: " + precio);
    }
    
}
