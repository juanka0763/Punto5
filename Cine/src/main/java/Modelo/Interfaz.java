/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modelo;

import javax.swing.JOptionPane;

/**
 *
 * @author juank
 */
public class Interfaz {
    
    public int Interfaz() {
        String menu = "=== SISTEMA DE VENTA DE BOLETAS ===\n"
                + "1. Procesar nueva venta\n"
                + "2. Ver reportes de facturación\n"
                + "3. Salir\n"
                + "Seleccione una opción:";
        
        int opcion = Integer.parseInt(JOptionPane.showInputDialog(menu));
        return opcion;
    }
    
    public int menuReportes() {
        String menu = "=== REPORTES ===\n"
                + "1. Ver resumen de ventas\n"
                + "2. Dinero recibido por promotora\n"
                + "3. Función más vendida\n"
                + "4. Volver al menú principal\n"
                + "Seleccione una opción:";
        
        int opcion = Integer.parseInt(JOptionPane.showInputDialog(menu));
        return opcion;
    }
    
  public Usuario ingresarDatosCliente() {
        String nombre = JOptionPane.showInputDialog("Ingrese el nombre del cliente:");
        
        int respuesta;
        do {
            String input = JOptionPane.showInputDialog(
                "¿El cliente tiene tarjeta de descuento?\n"
                + "1. Sí\n"
                + "2. No\n"
                + "Seleccione una opción:");
            
            respuesta = Integer.parseInt(input);
            
            if (respuesta != 1 && respuesta != 2) {
                JOptionPane.showMessageDialog(null, "Opción inválida. Debe seleccionar 1 o 2.");
            }
        } while (respuesta != 1 && respuesta != 2);
        
        boolean tieneTarjeta = (respuesta == 1);
        
        return new Usuario(nombre, tieneTarjeta);
    }
    
    public String seleccionarPromotora() {
        int input = Integer.parseInt(JOptionPane.showInputDialog(
                "Selecciona la promotora:\n"
                + "1. Cine Colombia\n"
                + "2. Royal Films\n"
                + "Ingrese su opción:"));
        
        return (input == 1) ? "Cine Colombia" : "Royal Films";
    }
    
    public String seleccionarTipoFuncion(String promotora) {
        String precios = "";
        if (promotora.equals("Cine Colombia")) {
            precios = "1. 3D ($9500)\n2. 35mm ($8000)";
        } else {
            precios = "1. 3D ($8500)\n2. 35mm ($6500)";
        }
        
        int input = Integer.parseInt(JOptionPane.showInputDialog(
                "Promotora: " + promotora + "\n"
                + "Seleccione el tipo de función:\n"
                + precios + "\n"
                + "Ingrese su opción:"));
        
        return (input == 1) ? "3D" : "35mm";
    }
    
    public int seleccionarSala() {
        int sala;
        do {
            sala = Integer.parseInt(JOptionPane.showInputDialog(
                    "Seleccione la sala (1-6):\n"
                            + "1. El paseo 8 \n"
                            + "2. Mas Rapidos y mas Furiosos que nunca \n"
                            + "3. La mordida del nueco 2 \n"
                            + "4. Superman \n"
                            + "5. Maze runner \n"
                            + "6. El Camino"));
            if (sala < 1 || sala > 6) {
                JOptionPane.showMessageDialog(null, "Sala inválida. Debe ser entre 1 y 6.");
            }
        } while (sala < 1 || sala > 6);
        
        return sala;
    }
    
    public int ingresarCantidadBoletas() {
        int cantidad;
        do {
            cantidad = Integer.parseInt(JOptionPane.showInputDialog(
                    "¿Cuántas boletas desea comprar?"));
            if (cantidad <= 0) {
                JOptionPane.showMessageDialog(null, "Debe comprar al menos 1 boleta.");
            }
        } while (cantidad <= 0);
        
        return cantidad;
    }
    
    public void despedida() {
        JOptionPane.showMessageDialog(null, 
            "¡Gracias por preferirnos!\n"
            + "¡Disfrute su película!");
    }
}
