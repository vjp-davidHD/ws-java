/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package t4e14;
import java.util.Scanner;
/**
 *
 * @author alumno
 */
public class T4E14 {
    //public static boolean valido; 
    /**
     * @param args the command line arguments
     */
    
    //Método para pedir un número
    public static int pedirNumero(){
        Scanner entrada = new Scanner(System.in);
        int num;
        System.out.print("Introduce un número:   ");
        num = entrada.nextInt();
        return num;
    }
    
    //Método para comprobar que el número introducido es mayor a 0
    public static boolean comprobarNumero(int num){
        boolean valido;
        if(num > 0){
            valido = true;
        }else{
            System.out.println("ERROR: Introduce un número mayor a 0");
            valido = false;
        }
        return valido;
    }
    
    //Método que calcula los multiplos de 3 y los muestra
    public static void mostrarNumero(int num){
        for(int i = 0; i < num; i++){
            if(i % 3 == 0){
                System.out.println(i);
            }
        }
    }
    
    public static void main(String[] args) {
        //Declaramos las variables número y válido
        int numero;
        boolean valido;
        
        /*Repetimos el bucle hasta que valido sea true 
            (el número introducido sea mayor a 0*/
        do{
            numero = pedirNumero();
            valido = comprobarNumero(numero);
        }while(valido == false);
        
        //Llmamamos al método que calculará los multiplos de 3 y los mostrará
        mostrarNumero(numero);
    }
    
}
