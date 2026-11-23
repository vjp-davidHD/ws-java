/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package t5e13;
import java.util.Scanner;
/**
 *
 * @author David
 */
public class T5E13 {

    /**
     * @param args the command line arguments
     */
    public static String pedirFrase(Scanner entrada){
        String frase;
        System.out.print("Introduce una frase: ");
        frase = entrada.nextLine();
        return frase;
    }
    
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        
        Saludo s1 = new Saludo(pedirFrase(entrada));
        Saludo.imprimirFrase(s1.getFrase());
    }
    
}
