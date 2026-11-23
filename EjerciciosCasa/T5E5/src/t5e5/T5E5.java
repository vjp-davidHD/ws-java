/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package t5e5;
import java.util.Scanner;
/**
 *
 * @author David
 */
public class T5E5 {

    public static double pedirNota(String asignatura, Scanner entrada){
        double nota;
        System.out.println("Por favor, introduzca la nota de " + asignatura + ":  ");
        nota = entrada.nextDouble();
        return nota;
    }
    
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        String asignatura = "Programación";
        double nota;
        
        Asignatura asi1 = new Asignatura(asignatura);
        nota = pedirNota(asignatura, entrada);
        asi1.setNota(nota);
        
        asignatura = "Lenguaje de Marcas";
        Asignatura asi2 = new Asignatura(asignatura);
        nota = pedirNota(asignatura, entrada);
        asi2.setNota(nota);
        
        asignatura = "Bases de Datos";
        Asignatura asi3 = new Asignatura(asignatura);
        nota = pedirNota(asignatura, entrada);
        asi3.setNota(nota);
        
        asignatura = "Entornos de Desarrollo";
        Asignatura asi4 = new Asignatura(asignatura);
        nota = pedirNota(asignatura, entrada);
        asi4.setNota(nota);
        
        asignatura = "Sistemas Informáticos";
        Asignatura asi5 = new Asignatura(asignatura);
        nota = pedirNota(asignatura, entrada);
        asi5.setNota(nota);
        
        asignatura = "Formación y Orientación laboral";
        Asignatura asi6 = new Asignatura(asignatura);
        nota = pedirNota(asignatura, entrada);
        asi6.setNota(nota);
        
        System.out.println("La media es : " + Asignatura.calcularMedia(asi1.getNota(),
                                                                       asi2.getNota(),
                                                                       asi3.getNota(),
                                                                       asi4.getNota(),
                                                                       asi5.getNota(),
                                                                       asi6.getNota()));
    
        
               
    }
    
}
