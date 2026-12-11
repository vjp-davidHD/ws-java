/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package t5e25;

/**
 *
 * @author David
 */
//Clase hija de Ordenador
public class Portatil extends Ordenador {
    //Atributos
    private String marca;
    private double tamanioPantalla;
    private double peso;
    
    //Constructores
    public Portatil () {
        super();
        marca = "";
        tamanioPantalla = 0;
        peso = 0;
    }
    
    public Portatil (int cantidadRAM,
                    int capacidadDD,
                    String modeloProcesador,
                    String modeloTG,
                    double precio,
                    String marca,
                    double tamanioPantalla,
                    double peso
                    ) {
    
        super(cantidadRAM, capacidadDD, modeloProcesador, modeloTG, precio);
        this.marca = marca;
        this.tamanioPantalla = tamanioPantalla;
        this.peso = peso;
    }
    
    //Getters y Setters
    public void setMarca (String marca) {
        this.marca = marca;
    }
    
    public String getMarca () {
        return marca;
    }
    
    public void setTamanioPantalla (double tamanioPantalla) {
        this.tamanioPantalla = tamanioPantalla;
    }
    
    public double getTamanioPantalla () {
        return tamanioPantalla;
    }
    
    public void setPeso (double peso) {
        this.peso = peso;
    }
    
    public double getPeso () {
        return peso;
    }
    
    // Mostrar valores
    public void mostrarPortatil () {
        super.mostrarOrdenador();
        System.out.println("Marca: " + marca);
        System.out.println("Tamaño de la pantalla: " + tamanioPantalla);
        System.out.println("Peso: " + peso);
    }
}
