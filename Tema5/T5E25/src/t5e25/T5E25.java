/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package t5e25;
import java.util.Scanner;
/**
 *
 * @author David
 */
public class T5E25 {

    /**
     * @param args the command line arguments
     */
    //Método para pedir Int
    public static int pedirNumeroInt  () {
        Scanner entrada = new Scanner(System.in);
        int numero;
        numero = entrada.nextInt();
        return numero;
    }
    
    //Método para pedir String
    public static String pedirString  () {
        Scanner entrada = new Scanner(System.in);
        String texto;
        texto = entrada.nextLine();
        return texto;
    }
    
    //Método para pedir Double
    public static double pedirNumeroDouble  () {
        Scanner entrada = new Scanner(System.in);
        double numero;
        numero = entrada.nextDouble();
        return numero;
    }
    
    //Método que controla que el monitos no sea menor a 14
    public static double controlarMonitor () {
        double tamanio;
        
        do{
            System.out.print("Introduce el tamaño del monitor: ");
            tamanio = pedirNumeroDouble();
            if(tamanio < 14) {
                System.out.println("[x] El tamaño debe ser mayor que 14");
            }
        }while(tamanio < 14);
        
        return tamanio; 
    }
    
    //Método que controla que el precio no sea menor a 0
    public static double controlarPrecio () {
        double precio;
        
        do {
            System.out.print("Introduce el precio: ");
            precio = pedirNumeroDouble();
            
            if (precio < 0){
                System.out.println("[x] El precio debe ser mayor a 0");
            }
        } while (precio < 0);
        
        return precio;
    }
    
    //Método que controla la capaciad del DD ara que sea múltiplo de 5
    public static int controlarCapacidadDD () {
        int capacidad;
        
        do {
            System.out.print("\nIntroduce la capacidad del disco duro: ");
            capacidad = pedirNumeroInt();
            
            if (capacidad % 5 != 0){
                System.out.println("[x] La cantidad debe ser múltiplo de 5");
            }
            
        } while (capacidad % 5 != 0);
        
        return capacidad;
    }
    
    //Método para elegir el procesador
    public static String elegirProcesador () {
        int valor;
        String modelo = "";
        boolean valido = false;
        System.out.println("--== ELIGE EL PROCESADOR ==--");
        System.out.println("-|1|-> Modelo1");
        System.out.println("-|2|-> Modelo2");
        System.out.println("-|3|-> Modelo3");
        System.out.println("-|4|-> Modelo4");
        System.out.println("-|5|-> Modelo5");
        System.out.print("-||-> ");
        
        
        do{
            valor = pedirNumeroInt();
            switch (valor) {
                case 1 -> {
                    modelo = "modelo1";
                    valido = true;
                }
                case 2 -> {
                   modelo = "modelo2";
                   valido = true;
                }
                case 3 -> {
                    modelo = "modelo3";
                    valido = true;
                }
                case 4 -> {
                    modelo = "modelo4";
                    valido = true;
                }
                case 5 -> {
                    modelo = "modelo5";
                    valido = true;
                }
                default -> {
                   System.out.println("Elige una opción válida");
                   valido = false;
               }
            }
        }while(!valido);
        
        return modelo;
    }
    
    public static void main(String[] args) {
        //Ordenador
        int discoDuro;
        int cantidadRAM;
        String modeloProcesador;
        String modeloTG;
        double precio;
        
        //Servidor
        double tamanioMonitor;
        String modeloTeclado;
        String modeloRaton;
        
        //Portatil
        String marca;
        double tamanioPantalla;
        double peso;
        
        //Introducimos los valores
        
        //----------= Servidor 1 =----------
        System.out.println("----------= Servidor 1 =----------");
        discoDuro = controlarCapacidadDD();
        System.out.print("Introduce la cantidad de RAM: ");
        cantidadRAM = pedirNumeroInt();
        modeloProcesador = elegirProcesador();
        System.out.print("Introduce la tarjeta gráfica: ");
        modeloTG = pedirString();
        precio = controlarPrecio();
        tamanioMonitor = controlarMonitor();
        System.out.print("Intrduce el modelo del teclado: ");
        modeloTeclado = pedirString();
        System.out.print("Intrduce el modelo del raton: ");
        modeloRaton = pedirString();
        
        Servidor s1 = new Servidor (cantidadRAM, discoDuro,  modeloProcesador, modeloTG, precio, tamanioMonitor, modeloTeclado, modeloRaton);
  
        
        //----------= Servidor 2 =----------
        System.out.println("----------= Servidor 2 =----------");
        discoDuro = controlarCapacidadDD();
        System.out.print("Introduce la cantidad de RAM: ");
        cantidadRAM = pedirNumeroInt();        
        modeloProcesador = elegirProcesador();       
        System.out.print("Introduce la tarjeta gráfica: ");
        modeloTG = pedirString();       
        precio = controlarPrecio();       
        tamanioMonitor = controlarMonitor();      
        System.out.print("Intrduce el modelo del teclado: ");
        modeloTeclado = pedirString();       
        System.out.print("Intrduce el modelo del raton: ");
        modeloRaton = pedirString();       
        
        Servidor s2 = new Servidor ();
        s2.setCantidadRAM(cantidadRAM);
        s2.setCapacidadDD(discoDuro);
        s2.setModeloProcesador(modeloProcesador);
        s2.setModeloTG(modeloTG);
        s2.setPrecio(precio);
        s2.setTamanioMonitor(tamanioMonitor);
        s2.setModeloTeclado(modeloTeclado);
        s2.setModeloRaton(modeloRaton);
        
        
        //----------= Portatil 1 =----------
        System.out.println("----------= Portatil 1 =----------");
        discoDuro = controlarCapacidadDD();     
        System.out.print("Introduce la cantidad de RAM: ");
        cantidadRAM = pedirNumeroInt();      
        modeloProcesador = elegirProcesador();     
        System.out.print("Introduce la tarjeta gráfica: ");
        modeloTG = pedirString();   
        precio = controlarPrecio();    
        System.out.print("Introduce la marca: ");
        marca = pedirString();    
        System.out.print("Intrduce el tamaño de la pantalla: ");
        tamanioPantalla = pedirNumeroDouble();    
        System.out.print("Intrduce el peso: ");
        peso = pedirNumeroDouble();     
        
        Portatil p1 = new Portatil (cantidadRAM, discoDuro,  modeloProcesador, modeloTG, precio, marca, tamanioPantalla, peso);
   
        
        //----------= Portatil 2 =----------
        System.out.println("----------= Portatil 2 =----------");
        discoDuro = controlarCapacidadDD();    
        System.out.print("Introduce la cantidad de RAM: ");
        cantidadRAM = pedirNumeroInt();    
        modeloProcesador = elegirProcesador();     
        System.out.print("Introduce la tarjeta gráfica: ");
        modeloTG = pedirString();        
        precio = controlarPrecio();        
        System.out.print("Introduce la marca: ");
        marca = pedirString();        
        System.out.print("Intrduce el tamaño de la pantalla: ");
        tamanioPantalla = pedirNumeroDouble();       
        System.out.print("Intrduce el peso: ");
        peso = pedirNumeroDouble();       
        
        Portatil p2 = new Portatil ();       
        p2.setCantidadRAM(cantidadRAM);
        p2.setCapacidadDD(discoDuro);
        p2.setModeloProcesador(modeloProcesador);
        p2.setModeloTG(modeloTG);
        p2.setPrecio(precio);
        p2.setMarca(marca);
        p2.setTamanioPantalla(tamanioPantalla);
        p2.setPeso(peso);
        
        
        //Mostramos
        System.out.println("\nServidor-1");
        s1.mostrarServidor();
        System.out.println("\nServidor-2");
        s2.mostrarServidor();
        System.out.println("\nPortatil-1");
        p1.mostrarPortatil();
        System.out.println("\nPortatil-2");
        p2.mostrarPortatil();
        
    } 
}
