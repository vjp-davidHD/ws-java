/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package t5e24;

/**
 *
 * @author alumno
 */
public class Producto {
    //Atributos
    private String fechaCaducidad;
    private int numeroLote;
    
    //Constructores
    public Producto(){
        fechaCaducidad = "";
        numeroLote = 0;
    }
    
    public Producto(String fechaCaducidad, int numeroLote){
        this.fechaCaducidad = fechaCaducidad;
        this.numeroLote = numeroLote;
    }
    
    //Getters y Setters
    public void setFechaCaducidad(String fechaCaducidad){
        this.fechaCaducidad = fechaCaducidad;
    }
    
    public String getFechaCaducidad(){
        return fechaCaducidad;
    }
    
    public void setNumeroLote(int numeroLote){
        this.numeroLote = numeroLote;
    }
    
    public int getNumeroLote () {
        return numeroLote;
    }
    
    //Mostrar valores
    @Override
    public String toString (){
        return "\nFecha caducidad: " + fechaCaducidad + "\n" +
               "Numero de lote: " + numeroLote +"\n";
    }
}


