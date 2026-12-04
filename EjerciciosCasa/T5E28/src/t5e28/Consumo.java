/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package t5e28;

/**
 *
 * @author David
 */
public class Consumo {
    private int kms;
    private int litros;
    private double vmed;
    private double pgas;
    
    public Consumo () {
        kms = 0;
        litros = 0;
        vmed = 0;
        pgas = 0;
    }
    
    public Consumo (int kms, int litros, double vmed, double pgas){
        this.kms = kms;
        this.litros = litros;
        this. vmed = vmed;
        this.pgas = pgas;
    }
    
    public void setKms (int kms) {
        this.kms = kms;
    } 
    
    public int getKms () {
        return kms;
    }
    
    public void setLitros (int litros) {
        this.litros = litros;
    } 
    
    public int getLitros () {
        return litros;
    }
    
    public void setVmed (double vmed) {
        this.vmed = vmed;
    }
    
    public double getVmed () {
        return vmed;
    }
    
    public void setPgas (double pgas) {
        this.pgas = pgas;
    }
    
    public double getPgas () {
        return pgas;
    }
    
    public double getTiempo () {  
        return kms / vmed;   
    }
    
    public double consumoMedio () {
        return (litros * 100) / kms;
    }
    
    public double consumoEuros () {
        return (litros * pgas * 100) / kms;
    }
    
    public void mostrarConsumo () {
        System.out.println("Kilometros: " + kms);
        System.out.println("Litros: " + litros);
        System.out.println("Velocidad media: " + vmed);
        System.out.println("Precio de la gasolina: " + pgas);
    }
    
}
