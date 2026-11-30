/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package t5e18;

/**
 *
 * @author David
 */
public class Numero {
    private int valor;
    
    public Numero(){
        valor = 0;
    }
    
    public Numero(int valor){
        this.valor = valor;
    }
    
    public void setValor(int valor){
        this.valor = valor;
    }
    
    public int getValor(){
        return valor;
    }
    
    public void mostrarValores(){
        System.out.println("Valor: " + valor);
    }
    
}
