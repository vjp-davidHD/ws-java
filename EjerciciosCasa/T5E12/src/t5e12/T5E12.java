/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package t5e12;
import java.util.Scanner;
/**
 *
 * @author David
 */
public class T5E12 {
                                    
    /**
     * @param args the command line arguments
     */
    public static double pedirValores(){
        Scanner entrada = new Scanner(System.in);
        double valor;
        System.out.println("Introduce el valor de un cateto: ");
        valor = entrada.nextInt();
        return valor;
    }
    public static double calcularHipotenusa(double n1, double n2){
        double resultado;
        resultado = Math.sqrt(n1 * n1 + n2 * n2);
        return resultado;
    }
    public static void mostrarResultado(double resultado){
        System.out.println("El resultado es: " + resultado);
    }
    public static void main(String[] args) {
        
        // TODO code application logic here
        Triangulo t1 = new Triangulo(pedirValores(), pedirValores());
        mostrarResultado(calcularHipotenusa(t1.getCateto1(), t1.getCateto2()));
    }
    
}
