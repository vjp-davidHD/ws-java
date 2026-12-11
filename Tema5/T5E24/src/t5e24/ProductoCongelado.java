/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package t5e24;

/**
 *
 * @author alumno
 */
//Clase hija de Producto
public class ProductoCongelado extends Producto {
    //Atributos
    private double temperaturaRecomendada;
    
    //Constructores
    public ProductoCongelado(){
        super();
        temperaturaRecomendada = 0;
    }
    
    public ProductoCongelado(String fechaCaducidad, int numeroLote, double temperaturaRecomendada){
        super(fechaCaducidad, numeroLote);
        this.temperaturaRecomendada = temperaturaRecomendada;
    }
    
    //Getters y Setters
    public void setTemperaturaRecomendada(Double temperaturaRecomendada){
        this.temperaturaRecomendada = temperaturaRecomendada;
    }
    
    public double getTemperaturaRecomendada(){
        return temperaturaRecomendada;
    }
    
    //Mostrar valores
    public String toString(){
        return super.toString() + "\n" +
                   "Temperatura recomendada: " + temperaturaRecomendada + "\n";
    }
}
