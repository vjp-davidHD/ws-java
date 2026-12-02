/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package t5e24;

/**
 *
 * @author alumno
 */
public class ProductoRefrigerado extends Producto {
    private int codigoOrganismo;
    
    public ProductoRefrigerado(){
        super();
        codigoOrganismo = 0;
    }
    
    public ProductoRefrigerado(String fechaCaducidad, int numeroLote, int codigoOrganismo){
        super(fechaCaducidad, numeroLote);
        this.codigoOrganismo = codigoOrganismo;
    }
    
    public void setCodigoOrganismo(int codigoOrganismo){
        this.codigoOrganismo = codigoOrganismo;
    }
    
    public int getCodigoOrganismo(){
        return codigoOrganismo;
    }
    
    public String toString(){
        return super.toString() + "\n" +
                 "Cádigo del organismode supervisión alimentaria: " + codigoOrganismo + "\n";
    }
}
