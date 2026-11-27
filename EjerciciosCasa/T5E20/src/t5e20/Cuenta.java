/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package t5e20;

/**
 *
 * @author alumno
 */
public class Cuenta {
    
    private double saldo;
    
    public Cuenta (){
        saldo = 0;
    }
    
    public Cuenta ( double saldo){
        
        this.saldo = saldo;
    }
    
    public void setSaldo(double saldo){
        this.saldo = saldo;
    }
    
    public double getSaldo(){
        return saldo;
    }
    
    public void ingresar (double c){
        saldo = saldo + c;
    }
    public void extraer (double c){
        saldo = saldo - c;
    }
    
    public void mostrarResultados(){
        System.out.println("Saldo: " + saldo);
    }
    
}
