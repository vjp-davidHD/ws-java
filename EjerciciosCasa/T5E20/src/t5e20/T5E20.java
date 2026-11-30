/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package t5e20;
import java.util.Scanner;
/**
 *
 * @author alumno
 */
public class T5E20 {

    /**
     * @param args the command line arguments
     */
    public static int pedirNumero(){
        Scanner entrada = new Scanner(System.in);
        int numero;
        numero = entrada.nextInt();
        return numero;
    }
    
    public static void mostrarMenu(){
        System.out.println("\n|1|-> Crear cuenta vacía");
        System.out.println("|2|-> Crear cuenta con saldo inicial");
        System.out.println("|3|-> Ingresar dinero");
        System.out.println("|4|-> Sacar dinero");
        System.out.println("|5|-> Ver saldo");
        System.out.println("|6|-> Salir");
    }
    
    public static void main(String[] args) {
        int opcion;
        int clave;
        int saldo;
        boolean cuentae = true;
        
        
        Cuenta c = null;
        
        do{
            mostrarMenu();
            System.out.print("Introduce una opción:  ");
            opcion = pedirNumero();
            
            switch(opcion){
                case 1 -> {
                    if(c == null){
                        System.out.print("Introduce la clave: ");
                        c = new CuentaClave(0, pedirNumero());
          
                    }else{
                        System.out.println("La cuenta ya existe");
                    }
                }
                
                case 2 -> {
                    if(c == null){
                        System.out.print("Introduce el saldo: ");
                        saldo = pedirNumero();
                        System.out.print("Introduce la clave: ");
                        clave = pedirNumero();
                        c = new CuentaClave(saldo, clave);
                    }else{
                        System.out.println("La cuenta ya existe");
                    }
                }
                
                case 3 -> {
                    System.out.print("Introduce el saldo a añadir:  ");
                    c.ingresar(pedirNumero());
                }
                
                case 4 -> {
                    System.out.print("Introduce la cantidad a retirar:  ");
                    c.extraer(pedirNumero());
                }
                
                case 5 -> {
                    System.out.println("Saldo:  ");
                    c.mostrarResultados();
                }
                
                case 6 -> {
                    System.out.println("Se está saliendo");
                }
            }
            
        }while(opcion != 6);
    }
    
}
