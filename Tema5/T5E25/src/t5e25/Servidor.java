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
public class Servidor extends Ordenador {
    //Atributos
    private double tamanioMonitor;
    private String modeloTeclado;
    private String modeloRaton;
    
    //Constructores
    public Servidor () {
        super();
        tamanioMonitor = 0;
        modeloTeclado = "";
        modeloRaton = "";
    }
    
    public Servidor (int cantidadRAM,
                    int capacidadDD,
                    String modeloProcesador,
                    String modeloTG,
                    double precio,
                    double tamanioMonitor,
                    String modeloTeclado,
                    String modeloRaton){
        
        super(cantidadRAM, capacidadDD, modeloProcesador, modeloTG, precio);
        this.tamanioMonitor = tamanioMonitor;
        this.modeloTeclado = modeloTeclado;
        this.modeloRaton = modeloRaton;
    }
   //Getters y Setters
    public void setTamanioMonitor (double tamanioMonitor) {
        this.tamanioMonitor = tamanioMonitor;
    }
    
    public double getTamanioMonitor () {
        return tamanioMonitor;
    }
    
    public void setModeloTeclado (String modeloTeclado) {
        this.modeloTeclado = modeloTeclado;
    }
    
    public String getModeloTeclado () {
        return modeloTeclado;
    }
    
    public void setModeloRaton (String modeloRaton) {
        this.modeloRaton = modeloRaton;
    }
    
    public String getModeloRaton () {
        return modeloRaton;
    }
    
    //Mostrar valores
    public void mostrarServidor () {
        super.mostrarOrdenador();
        System.out.println("Tamaño del monitor: " + tamanioMonitor);
        System.out.println("Modelo del teclado: " + modeloTeclado);
        System.out.println("Modelo del ratón: " + modeloRaton);
    }
    
    
}
