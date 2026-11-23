/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package t5e11;
import java.util.Scanner;
/**
 *
 * @author David
 */

public class Test {
    
    public static int sumarValores(int v1, int v2){
        int resultado; 
        resultado = v1 + v2;
        return resultado;
    }
    
    public static int multiplicarValores(int v1, int v2){
        int resultado;
        resultado = v1 * v2;
        return resultado;
    }
    
    public static int pedirNumero(Scanner entrada){
        int numero;
        System.out.println("Introduce un número:  ");
        numero = entrada.nextInt();
        return numero;
    }
}
