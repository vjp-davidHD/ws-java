/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package t5e20;

/**
 *
 * @author alumno
 */
public class CuentaClave extends Cuenta {
    private int clave;
    
    public CuentaClave(double saldo, int clave){
        super(saldo);
        this.clave = clave;
    }
    
    public CuentaClave(){
        super();
        clave = 0;
    }
    
    public void setClave(int clave){
        this.clave = clave;
    }
    
    public int getClave(){
        return clave;
    }
    
    
    @Override 
    public void extraer(double c){
        if(getSaldo() >= c){
             setSaldo(getSaldo() - c);
        }else{
            System.out.println("[X] Saldo insuficiente");
        }
    }
    
    public void mostrarCuentaClave(){
        super.mostrarResultados();
        System.out.println("Clave: " + clave);
    }
    
}
