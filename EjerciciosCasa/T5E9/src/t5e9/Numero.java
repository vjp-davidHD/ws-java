/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package t5e9;

/**
 *
 * @author David
 */
public class Numero {
    private int numero;
    
    Numero(int n){
        numero = n;
    }
    
    public  void setNumero(int n){
        numero = n;
    }
    
    public int getNumero(){
        return numero;
    }
    
    public static int compararNumeros(int n1, int n2, int n3){
        int temp;
        if(n1 < n2){ temp = n1; n1 = n2; n2 = temp;}
        if(n2 < n3){ temp = n2; n2 = n3; n3 = temp;}
        
        if(n1 < n2){ temp = n1; n1 = n2; n2 = temp;}
        return n1;
    }
    
    public static void mostrarNumero(int numero){
        System.out.println("El número mayor es: " + numero);
    }
}
