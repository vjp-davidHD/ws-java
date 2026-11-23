/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package t5e8;
import java.util.Scanner;
/**
 *
 * @author David
 */
public class Test {
    Scanner entrada = new Scanner(System.in);
    
    private static int numero;
    
    public static int pedirNumero(Scanner entrada){
        int numero;
        System.out.println("Introduce un número: ");
        numero = entrada.nextInt();
        return numero;
    }
    
    Numero n1 = new Numero(numero);
}
