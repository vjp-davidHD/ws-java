/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package t5e10;

/**
 *
 * @author David
 */
public class Numero {
    private int valor;
    
    Numero(int v){
        valor = v;
    }
    
    public void setValor(int v){
        valor = v;
    }
    
    public int getValor(){
        return valor;
    }
    
    public static String ordenarNumeros(int n1, int n2, int n3, int n4){
        int temp;
        for(int i = 0; i < 3; i++){
            if(n1 > n2){
                temp = n1;
                n1 = n2;
                n2 = temp;
            }
            
            if (n2 > n3) {
                temp = n2;
                n2 = n3;
                n3 = temp;
            }
            
            if (n3 > n4) {
            temp = n3;
            n3 = n4;
            n4 = temp;
            }
        }
        return "Los números odenados de menor a mayor son: " + n1 + " "
                                                             + n2 + " "
                                                             + n3 + " "
                                                             + n4;
        
        
    }
    
    public static void mostrarResultado(String resultado){
        System.out.println(resultado);
    }
    
}
