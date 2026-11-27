/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package t5e18;

/**
 *
 * @author alumno
 */
public class Numero {
    
    private int valor;
    
    Numero(){
        valor = 0;
    }
    
    Numero(int valor){
        this.valor = valor;
    }
    
    public void setValor(int valor){
        this.valor = valor;
    }
    
    public int getValor(){
        return valor;
    }
    
    public void mostarNumeros(){
        System.out.println("Numero: " + this.valor);
    }
}
