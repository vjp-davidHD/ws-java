/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package t5e28;
import java.util.Scanner;
/**
 *
 * @author David
 */
public class T5E28 {

    /**
     * @param args the command line arguments
     */
    public static int pedirInt () {
        Scanner entrada = new Scanner(System.in);
        return entrada.nextInt();
    }
    
    public static double pedirDouble () {
        Scanner entrada = new Scanner(System.in);
        return entrada.nextDouble();
    }
    
    public static void main(String[] args) {
        
        int kms;
        int litros;
        double vmed;
        double pgas;
        
        System.out.print("Introduce los kms: ");
        kms = pedirInt();
        
        System.out.print("Introduce los litros: ");
        litros = pedirInt();
        
        System.out.print("Introduce la velocidad media: ");
        vmed = pedirDouble();
        
        System.out.print("Introduce el precio de la gasolina: ");
        pgas = pedirDouble();
        
        Consumo c1 = new Consumo (kms, litros, vmed, pgas);
        
        System.out.println("\nTiempo empleado: ");
        System.out.println(c1.getTiempo());
        
        System.out.println("Consumo medio: ");
        System.out.println(c1.consumoMedio());
        
        System.out.println("Consumo medio en euros: ");
        System.out.println(c1.consumoEuros());
    }
    
}
