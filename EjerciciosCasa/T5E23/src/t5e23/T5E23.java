/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package t5e23;

/**
 *
 * @author David
 */
public class T5E23 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Vehiculo v1 = new Vehiculo("3455 SDF", "Modelo1", 110);
        Vehiculo v2 = new Vehiculo("2344 THH", "Modelo2", 100);
        
        Taxi t1 = new Taxi(v1, 1);
        Autobus a1 = new Autobus(v2, 50);
        
        
        Taxi t2 = new Taxi();
        Autobus a2 = new Autobus();
        
        t2.setMatricula("2356 SDG");
        t2.setModelo("modelo3");
        t2.setPotenciaCV(90);
        t2.setNumeroLicencia(2);
        
        a2.setMatricula("5468 JKL");
        a2.setModelo("modelo4");
        a2.setPotenciaCV(125);
        a2.setNumeroPlazas(55);
        
        t1.mostrarTaxi();
        a1.mostrarAutobus();
        t2.mostrarTaxi();
        a2.mostrarAutobus();
        
        
        
        
        
    }
}
