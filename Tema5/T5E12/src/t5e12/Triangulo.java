/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package t5e12;

/**
 *
 * @author David
 */

//Clase Triangulo
public class Triangulo {
    
    //Atributos
    private double cateto1;
    private double cateto2;
    
    //Constructor
    Triangulo(double c1, double c2){
        cateto1 = c1;
        cateto2 = c2;
    }
    
    //Getters y Setters
    public void setCateto1(double c1){
        cateto1 = c1;
    }
    
    public double getCateto1(){
        return cateto1;
    }
    
    public void setCateto2(double c2){
        cateto1 = c2;
    }
    
    public double getCateto2(){
        return cateto2;
    }
    
    //Mostrar triángulo
    public void mostrarTriangulo () {
        System.out.println("Cateto1: " + cateto1);
        System.out.println("Cateto2: " + cateto2);
    }
}
