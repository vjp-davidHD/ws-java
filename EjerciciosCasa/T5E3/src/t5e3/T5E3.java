/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package t5e3;

/**
 *
 * @author David
 */
public class T5E3 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Rueda r1 = new Rueda();
        r1.setMaterial("material1");
        r1.setPulgadas(10);
        System.out.println("Rueda1");
        System.out.println("Material: " + r1.getMaterial() + " Pulgadas: " + r1.getPulgadas());
        
        Rueda r2 = new Rueda();
        r2.setMaterial("material2");
        r2.setPulgadas(20);
        System.out.println("Rueda2");
        System.out.println("Material: " + r2.getMaterial() + " Pulgadas: " + r2.getPulgadas());
        
        Coche c1 = new Coche();
        c1.setMarca("Marca1");
        c1.setModelo("Modelo1");
        c1.setRueda(r1);
        System.out.println("Coche1");
        System.out.println("Marca: " + c1.getMarca() + " Modelo: " + c1.getModelo() + " RMaterial: " + c1.getRueda().getMaterial() + " RPulgada: " + c1.getRueda().getPulgadas());
        
        Coche c2 = new Coche();
        c2.setMarca("Marca2");
        c2.setModelo("Modelo2");
        c2.setRueda(r1);
        System.out.println("Coche2");
        System.out.println("Marca: " + c2.getMarca() + " Modelo: " + c2.getModelo() + " RMaterial: " + c2.getRueda().getMaterial() + " RPulgada: " + c2.getRueda().getPulgadas());
        
        Coche c3 = new Coche();
        c3.setMarca("Marca3");
        c3.setModelo("Modelo3");
        c3.setRueda(r2);
        System.out.println("Coche3");
        System.out.println("Marca: " + c3.getMarca() + " Modelo: " + c3.getModelo() + " RMaterial: " + c3.getRueda().getMaterial() + " RPulgada: " + c3.getRueda().getPulgadas());
    }
}