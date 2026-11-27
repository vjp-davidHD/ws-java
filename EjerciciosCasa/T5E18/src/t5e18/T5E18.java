/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package t5e18;
import java.util.Scanner;
/**
 *
 * @author alumno
 */
public class T5E18 {

    /**
     * @param args the command line arguments
     */
    public static int pedirNumero(){
        int numero;
        Scanner entrada = new Scanner(System.in);
        System.out.print("Introduce un número: ");
        numero = entrada.nextInt();
        return numero;
    }
    
    public static void mostrarOpciones(){
        
        System.out.println("|1|- Sumar los números");
        System.out.println("|2|- Restar los números");
        System.out.println("|3|- Multiplicar los números");
        System.out.println("|4|- Dividir los números");
        System.out.println("|5|- Salir del programa");
        
    }
    
    public static void main(String[] args) {
        int dato = 0;
        int resultado;
        
        Numero n1 = new Numero(pedirNumero());
        Numero n2 = new Numero(pedirNumero());
        
        do{
            mostrarOpciones();
            dato = pedirNumero();
            switch(dato){
                case 1 -> {
                    resultado = n1.getValor() + n2.getValor();
                    System.out.println("\nLa suma es: " + resultado);     
                }
                
                case 2 -> {
                    resultado = n1.getValor() - n2.getValor();
                    System.out.println("\nLa resta es: " + resultado);
                }
                
                case 3 -> {
                    resultado = n1.getValor() * n2.getValor();
                    System.out.println("\nLa multiplicación es: " + resultado);
                }
                
                case 4 -> {
                    try{
                        resultado = n1.getValor() / n2.getValor();
                    }catch(ArithmeticException e){
                        System.out.println("\nERROR: No se puede dividir por 0, resultado = 0");
                        resultado = 0;
                    }
                }
                
                case 5 -> {
                    System.out.println("\\nHa salido del programa");
                }
            }
            
        }while(dato != 5);
        // TODO code application logic here
    }
    
}
