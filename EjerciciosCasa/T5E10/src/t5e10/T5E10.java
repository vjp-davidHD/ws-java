/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package t5e10;
import java.util.Scanner;
/**
 *
 * @author David
 */
public class T5E10 {

    /**
     * @param args the command line arguments
     */
    public static int pedirNumero(Scanner entrada){
        int numero;
        System.out.println("Introduce un número: ");
        numero = entrada.nextInt();
        return numero;
    }
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        
        Numero n1 = new Numero(pedirNumero(entrada));
        Numero n2 = new Numero(pedirNumero(entrada));
        Numero n3 = new Numero(pedirNumero(entrada));
        Numero n4 = new Numero(pedirNumero(entrada));
        
        Numero.mostrarResultado(Numero.ordenarNumeros(n1.getValor(), n2.getValor(), n3.getValor(), n4.getValor()));
    }
    
}
