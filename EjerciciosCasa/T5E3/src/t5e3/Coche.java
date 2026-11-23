/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package t5e3;

/**
 *
 * @author David
 */
public class Coche {
    private String marca;
    private String modelo;
    private Rueda rueda;
    
    public void setMarca(String mar){
        marca = mar;
    }
    
    public String getMarca(){
        return marca;
    }
    
    public void setModelo(String mod){
        modelo = mod;
    }
    
    public String getModelo(){
        return modelo;
    }
    
    public void setRueda(Rueda r){
        rueda = r;
    }
    
    public Rueda getRueda(){
        return rueda;
    }
    
}
