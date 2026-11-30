/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package t5e19;
import java.util.Scanner;
/**
 *
 * @author David
 */
public class T5E19 {

    /**
     * @param args the command line arguments
     */
    public static int pedirInt(){
        Scanner entrada = new Scanner(System.in);
        int num;
        num = entrada.nextInt();
        return num;
    }
    
    public static String pedirString(){
        Scanner entrada = new Scanner(System.in);
        String texto;
        texto = entrada.nextLine();
        return texto;
    }   
    
    public static void main(String[] args) {
        String nombre;
        int horas;
        int tarifa;
        
        System.out.print("\nIntroduce el nombre del primer empleado: ");
        nombre = pedirString();
        System.out.print("Introduce las horas del primer empleado: ");
        horas = pedirInt();
        System.out.print("Introduce la tarifa del primer empleado:  ");
        tarifa = pedirInt();
        
        Empleado e1 = new Empleado(nombre, horas, tarifa);
        
        System.out.print("\nIntroduce el nombre del segundo empleado: ");
        nombre = pedirString();
        System.out.print("Introduce las horas del segundo empleado: ");
        horas = pedirInt();
        System.out.print("Introduce la tarifa del segundo empleado:  ");
        tarifa = pedirInt();
        
        Empleado e2 = new Empleado(nombre, horas, tarifa);
        
        System.out.print("\nIntroduce el nombre del tercer empleado: ");
        nombre = pedirString();
        System.out.print("Introduce las horas del tercer empleado: ");
        horas = pedirInt();
        System.out.print("Introduce la tarifa del tercer empleado:  ");
        tarifa = pedirInt();
        
        Empleado e3 = new Empleado(nombre, horas, tarifa);
        
        System.out.println("\n---= Empleado1 =---");
        e1.mostrarValores();
        System.out.println("\n---= Empleado2 =---");
        e2.mostrarValores();
        System.out.println("\n---= Empleado3 =---");
        e3.mostrarValores();
    }
    
}
