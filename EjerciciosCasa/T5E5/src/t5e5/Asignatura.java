/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package t5e5;

/**
 *
 * @author David
 */
public class Asignatura {
    private String nombre;
    private double nota;
    
    Asignatura(String nom){
        this.nombre = nom;
    }
    
    public void setNombre(String nom){
        nombre = nom;
    }
    
    public String getNombre(){
        return nombre;
    }
    
    public void setNota(double not){
        nota = not;
    }
    
    public double getNota(){
        return nota;
    }
    
    public static double calcularMedia(double nota1, double nota2, double nota3, double nota4, double nota5, double nota6){
        double media;
        
        media = (nota1 + nota2 + nota3 + nota4 + nota5 + nota6) / 6;
        return media;
    }
}
