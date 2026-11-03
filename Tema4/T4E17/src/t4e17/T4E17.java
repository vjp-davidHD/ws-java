/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package t4e17;
import java.util.Scanner;
/**
 *
 * @author alumno
 */
public class T4E17 {

    /**
     * @param args the command line arguments
     */
    
    //Método que se encarga de pedir una letra en char 
    public static char pedirLetra(){
        Scanner entrada = new Scanner(System.in);
        char letra;
        System.out.print("Introudce una letra (en minusculas):   ");
        letra = entrada.nextLine().charAt(0);
        return letra;
    }
    
    //Método que se encarga de crear una letra aleatoria
    public static char randomLetra(){
        int randomNum =  (int) (Math.random() * 26) + 97;
        char randomLetra = (char) randomNum;
        return randomLetra;
    }
    
    /*Método que compara la letra introducida con la creada y 
    en base a eso avisa si es mayor menor o fue adivinada*/
    public static boolean compararLetras(char letra, char letraRandom){
        boolean acierto = false;
        if (letraRandom > letra) {
            System.out.println("La letra es mayor");
        } else if (letraRandom < letra){
            System.out.println("La letra es menor");
        } else {
            System.out.println("Has acertado");
            acierto = true;
        }
        return acierto;
    }
    
    public static void main(String[] args) {
        //Declaramos las variables 
        int intentos = 0;
        char randLetra;
        boolean acierto;
        
        //Llmamos a la funcioón random letra
        randLetra = randomLetra();
        
            /*Repetimos el bucle hasta que acierto sea positivo 
        (la letra sea adivinada)*/
        do {
            acierto = compararLetras(pedirLetra(), randLetra);
            intentos++;
        } while(!acierto);
        
        //Imprimimos el número de intentos
        System.out.println("Numero de intentos: " + intentos);
    }
    
}
