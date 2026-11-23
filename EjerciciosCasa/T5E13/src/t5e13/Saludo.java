/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package t5e13;
import java.util.Scanner;
/**
 *
 * @author David
 */
public class Saludo {
    private String frase;
    
    Saludo(String f){
        frase = f;
    }
    
    public void setFrase(String f){
        frase = f;
    }
    
    public String getFrase(){
        return frase;
    }
    
    
    
    public static void imprimirFrase(String frase){
        for(int i = 0; i < 5; i++){
            System.out.println(frase);
        }
    }
}
