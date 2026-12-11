/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package t5e24;

/**
 *
 * @author alumno
 */
public class T5E24 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        
        //Creamos un objeto con cada clase
        Producto p1 = new Producto("13-12-2026", 3);
        ProductoRefrigerado pr1 = new ProductoRefrigerado("4-1-2027", 12, 2345);
        ProductoCongelado pc1 = new ProductoCongelado("27-12-2026", 28, -5.5);
        ProductoFresco pf1 = new ProductoFresco("7-12-2026", 14, "Portugal", "2-12-2026");
        
        //Los mostramos
        System.out.println( "--== Producto normal ==--" + "\n" + p1);
        System.out.println("--== Producto Refrigerado ==--" + "\n" +pr1);
        System.out.println("--== Producto Congelado ==--" + "\n" +pc1);
        System.out.println("--== Producto Fresco ==--" + "\n" +pf1);
    }
    
}
