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
public class ProductoFresco extends Producto{
    //Atributos
    private String paisDeOrigen;
    private String fechaEnvasado;
    
    
    //Constructores
    public ProductoFresco(){
        super();
        paisDeOrigen = "";
        fechaEnvasado = "";
    }
    
    public ProductoFresco(String fechaCaducidad, int numeroLote, String paisDeOrigen, String fechaEnvasado){
        super(fechaCaducidad, numeroLote);
        this.paisDeOrigen = paisDeOrigen;
        this.fechaEnvasado = fechaEnvasado;
    }
    
    //Getters y Setters
    public void setPaisDeOrigen(String paisDeOrigen){
        this.paisDeOrigen = paisDeOrigen;
    }
    
    public String getPaisDeOrigen(){
        return paisDeOrigen;
    }
    
    public void setFechaEnvasado(String fechaEnvasado){
        this.fechaEnvasado = fechaEnvasado;
    }
    
    //Mostrar resultados
    @Override
    public String toString(){
        return super.toString() + "\n" +
                "Pais de origen: " + paisDeOrigen + "\n" +
                "Fecha de envasado: " + fechaEnvasado + "\n";
    }
}
