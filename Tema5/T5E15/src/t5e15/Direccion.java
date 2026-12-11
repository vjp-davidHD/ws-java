/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package t5e15;

/**
 *
 * @author alumno
 */
public class Direccion {
    
    //Atributos
    private String calle;
    private int numero;
    private String piso;
    private String ciudad;
    
    //Constructores
    public Direccion () {
        calle = "";
        numero = 0;
        piso = "";
        ciudad = "";
    }
    
    public Direccion (String calle,
                      int numero,
                      String piso,
                      String ciudad) {
    
        this.calle = calle;
        this.numero = numero;
        this.piso = piso;
        this.ciudad = ciudad;
    }
    
    //Getters y Setters
    public void setCalle (String calle) {
        this.calle = calle;
    }
    
    public String getCalle () {
        return calle;
    }
    
    public void setNumero (int Numero) {
        this.numero = numero;
    }
    
    public int getNumero () {
        return numero;
    }
    
    public void setPiso (String piso) {
        this.piso = piso;
    }
    
    public String getPiso () {
        return piso;
    }
    
    public void setCiudad (String ciudad) {
        this.ciudad = ciudad;
    }
    
    public String getCiudad () {
        return ciudad;
    }
    
    //Mostrar valores
    public void mostarDireccion () {
        System.out.println("Calle: " + calle);
        System.out.println("Numero: " + numero);
        System.out.println("Piso: " + piso);
        System.out.println("Ciudad: " + ciudad);
    }
}
