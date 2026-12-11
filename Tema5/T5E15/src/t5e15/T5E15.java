/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package t5e15;

/**
 *
 * @author alumno
 */
public class T5E15 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        //Creamos tres objetos dirección
        Direccion d1 = new Direccion("calle1", 4, "2A", "Salamanca");
        Direccion d2 = new Direccion("calle6", 9, "1D", "Madrid");
        Direccion d3 = new Direccion("calle2", 3, "4A", "Cáceres");
        
        //Creamos tres objetos empleados usando los dirección que creamos antes
        Empleado e1 = new Empleado("Mario", 1500, d1);
        Empleado e2 = new Empleado("Luis", 1800, d2);
        Empleado e3 = new Empleado("Ana", 2200, d3);
        
        //Los mostramos
        e1.mostrarEmpleado();
        System.out.println("");
        e2.mostrarEmpleado();
        System.out.println("");
        e3.mostrarEmpleado();
    }
    
}
