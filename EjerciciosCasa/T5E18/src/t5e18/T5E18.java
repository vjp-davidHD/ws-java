/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package t5e18;
import java.util.Scanner;
/**
 *
 * @author David
 */
public class T5E18 {

    /**
     * @param args the command line arguments
     */
    public static int pedirNumero(){
        Scanner entrada = new Scanner(System.in);
        int num;
        System.out.print("Introduce un número: ");
        num = entrada.nextInt();
        return num;
    }
    
    public static void mostrarMenu(){
        System.out.println("\n1.-Sumar los números");
        System.out.println("2.-Restar los números");
        System.out.println("3.-Multiplicar los números");
        System.out.println("4.-Dividir los números");
        System.out.println("5.Salir del programa");
    }
    
    public static void main(String[] args) {
        int opcion = 0;
        int valor;
        Numero n1 = new Numero(pedirNumero());
        Numero n2 = new Numero(pedirNumero());
        
        do{
            mostrarMenu();
            opcion = pedirNumero();
            switch(opcion){
                case 1 -> {
                    valor = Operaciones.sumarNumeros(n1.getValor(), n2.getValor());
                    System.out.println("La suma es de: " + valor);
                }
                
                case 2 -> {
                    valor = Operaciones.restarNumero(n1.getValor(), n2.getValor());
                    System.out.println("La resta es de: " + valor);
                }
                
                case 3 -> {
                    valor = Operaciones.multiplicarNumeros(n1.getValor(), n2.getValor());
                    System.out.println("La multiplicación es de: " + valor);
                }
                
                case 4 -> {
                    try{
                        valor = Operaciones.dividirNumeros(n1.getValor(), n2.getValor());
                        System.out.println("La división es de: " + valor);
                    }catch(ArithmeticException e){
                        System.out.println("ERROR: " + e.getMessage());
                        System.out.println("Error en la división");
                    }
                }
                
                case 5 -> {
                    System.out.println("--= Saliendo del programa =--");
                }
                
                default -> {
                    System.out.println("Introduzca una opción válida");
                }
                
            }
        }while(opcion != 5);
    }
    
}
