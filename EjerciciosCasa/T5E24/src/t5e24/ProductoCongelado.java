/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package t5e24;

/**
 *
 * @author alumno
 */
public class ProductoCongelado extends Producto {
    private double temperaturaRecomendada;
    
    public ProductoCongelado(){
        super();
        temperaturaRecomendada = 0;
    }
    
    public ProductoCongelado(String fechaCaducidad, int numeroLote, double temperaturaRecomendada){
        super(fechaCaducidad, numeroLote);
        this.temperaturaRecomendada = temperaturaRecomendada;
    }
    
    public void setTemperaturaRecomendada(Double temperaturaRecomendada){
        this.temperaturaRecomendada = temperaturaRecomendada;
    }
    
    public double getTemperaturaRecomendada(){
        return temperaturaRecomendada;
    }
    
    public String toString(){
        return super.toString() + "\n" +
                   "Temperatura recomendada: " + temperaturaRecomendada + "\n";
    }
}
