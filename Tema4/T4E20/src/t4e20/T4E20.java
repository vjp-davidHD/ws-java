/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package t4e20;
import java.util.Scanner;
/**
 *
 * @author alumno
 */
public class T4E20 {
    //Declaramos las constantes 
    public static final String CAPITAL = "Madrid";
    public static final String DESCUBRIDOR = "Colon";
    /**
     * @param args the command line arguments
     */
    //Método que se encarga de pedir una capital al usuario
    public static String pedirCapital() {
        Scanner entrada = new Scanner(System.in);
        String respuesta;
        System.out.println("Introduce la capital de España");
        respuesta = entrada.nextLine();
        return respuesta;
    }
    
    //Método que se encarga de pedir un descubridor al usuario
    public static String pedirDescubridor() {
        Scanner entrada = new Scanner(System.in);
        String respuesta;
        System.out.println("Introduce el descubridor de America");
        respuesta = entrada.nextLine();
        return respuesta;
    }
    
    /* Método que imprime la nota segun las respuestas dadas, comparando con if */
    public static void compararRespuestas (String capital, String descubridor){
        // Si se acierta las dos se imprime un 10
        if(capital.equals(CAPITAL) && descubridor.equals(DESCUBRIDOR)){
            System.out.println("Has sacado un 10");
        }else if(capital.equals(CAPITAL) || descubridor.equals(DESCUBRIDOR)){
            // Si acerta una se imprime 5
            System.out.println("Has sacado un 5");
        }else{
            // Si no acerta ninguna se imprime 0
            System.out.println("Has sacado un 0");
        }
    }
    
    public static void main(String[] args) {
        //Llamamos a los métodos
        compararRespuestas(pedirCapital(), pedirDescubridor());
    }
    
}
