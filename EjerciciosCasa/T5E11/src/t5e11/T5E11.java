/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package t5e11;
import java.util.Scanner;
/**
 *
 * @author David
 */
public class T5E11 {

    /**
     * @param args the command line arguments
     */
    
    
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        int num1; 
        int num2;
        
        Numero n1 = new Numero();
        Numero n2 = new Numero();
        
        n1.setValor(Test.pedirNumero(entrada));
        n2.setValor(Test.pedirNumero(entrada));
        
        if(n1.getValor() > 10){
            int resultado = Test.multiplicarValores(n1.getValor(), n2.getValor());
            System.out.println("La multiplicación da: " + resultado);
        }else{
            int resultado = Test.sumarValores(n1.getValor(), n2.getValor());
            System.out.println("La suma da: " + resultado);
        }
        
        // TODO code application logic here
    }
    
}
