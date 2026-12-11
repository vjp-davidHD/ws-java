/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package t5e15;

/**
 *
 * @author alumno
 */
public class Empleado {
    //Atributos, añadiendo Direccion de la clase Direccion
    private String nombre;
    private int salario;
    private Direccion direccion;
    
    //Constructores
    public Empleado () {
        nombre = "";
        salario = 0;
        direccion = new Direccion();
    }
    
    public Empleado (String nombre,
                     int salario,
                     Direccion direccion) {
    
        this.nombre = nombre;
        this.salario = salario;
        this.direccion = direccion;
    }
    
    //Getters y Setters
    public void setNombre (String nombre) {
        this.nombre = nombre;
    }
    
    public String getNombre () {
        return nombre;
    }
    
    public void setSalario (int salario) {
        this.salario = salario;
    }
    
    public int getSalario () {
        return salario;
    }
    
    public void setDireccion (Direccion direccion) {
        this.direccion = direccion;
    }
    
    public Direccion getDireccion () {
        return direccion;
    }
    
    //Mostrar Valores
    public void mostrarEmpleado () {
        System.out.println("Nombre: " + nombre);
        System.out.println("Slario: " + salario);
        direccion.mostarDireccion();
    }
}
