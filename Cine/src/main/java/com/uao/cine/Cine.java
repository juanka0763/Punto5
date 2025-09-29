/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */
package com.uao.cine;

import Modelo.*;
import javax.swing.JOptionPane;

public class Cine {

    private static int totalFacturas = 0;

    private static double dineroCineColombia = 0;
    private static double dineroRoyalFilms = 0;

 
    private static int boletas3D = 0;
    private static int boletas35mm = 0;

    private static Factura ultimaFactura = null;

    private static Interfaz interfaz = new Interfaz();

    public static void main(String[] args) {
        boolean continuar = true;

        while (continuar) {
            int opcion = interfaz.Interfaz();
            do {

                switch (opcion) {
                    case 1:
                        procesarNuevaVenta();
                        break;
                    case 2:
                        mostrarMenuReportes();
                        break;
                    case 3:
                        interfaz.despedida();
                        continuar = false;
                        break;
                    default:
                        JOptionPane.showMessageDialog(null, "Opción inválida. Intente nuevamente.");
                        break;

                }
                if (opcion > 3) {
                    JOptionPane.showMessageDialog(null, "Por favor ingrese un número válido.");
                }
            } while (opcion > 3);
        }
    }

    public static void procesarNuevaVenta() {
        try {

            Usuario usuario = interfaz.ingresarDatosCliente();

            String promotora = interfaz.seleccionarPromotora();


            String tipoFuncion = interfaz.seleccionarTipoFuncion(promotora);

            int sala = interfaz.seleccionarSala();

            int cantidadBoletas = interfaz.ingresarCantidadBoletas();

            Factura factura = new Factura(usuario, promotora, tipoFuncion, cantidadBoletas, sala);

            JOptionPane.showMessageDialog(null, factura.toString());

            actualizarEstadisticas(factura);

            ultimaFactura = factura;

            JOptionPane.showMessageDialog(null, "¡Venta procesada exitosamente!");

        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(null, "Error: Ingrese valores numéricos válidos.");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Error procesando la venta: " + e.getMessage());
        }
    }

    private static void actualizarEstadisticas(Factura factura) {
        totalFacturas++;

        if (factura.getPromotora().equals("Cine Colombia")) {
            dineroCineColombia += factura.getTotalConDescuento();
        } else if (factura.getPromotora().equals("Royal Films")) {
            dineroRoyalFilms += factura.getTotalConDescuento();
        }

        if (factura.getTipoFuncion().equals("3D")) {
            boletas3D += factura.getCantidadBoletas();
        } else if (factura.getTipoFuncion().equals("35mm")) {
            boletas35mm += factura.getCantidadBoletas();
        }
    }

    public static void mostrarMenuReportes() {
        boolean volverMenu = false;

        while (!volverMenu) {
            int opcion = interfaz.menuReportes();
            do {
                

                switch (opcion) {
                    case 1:
                        mostrarResumenVentas();
                        break;
                    case 2:
                        mostrarDineroRecibidoPorPromotora();
                        break;
                    case 3:
                        mostrarFuncionMasVendida();
                        break;
                    case 4:
                        volverMenu = true;
                        break;
                    default:
                        JOptionPane.showMessageDialog(null, "Opción inválida. Intente nuevamente.");
                        break;
                }
                if (opcion >5){JOptionPane.showMessageDialog(null, "Por favor ingrese un número válido.");}
            } while (opcion >5); 
                
            
        }
    }

    public static void mostrarResumenVentas() {
        if (totalFacturas == 0) {
            JOptionPane.showMessageDialog(null, "No hay ventas registradas.");
            return;
        }

        String resultado = "=== RESUMEN DE VENTAS ===\n";
        resultado += "Total de facturas procesadas: " + totalFacturas + "\n\n";

        if (ultimaFactura != null) {
            resultado += "ULTIMA FACTURA PROCESADA:\n";
            resultado += ultimaFactura.toString() + "\n\n";
        }

        resultado += "ESTADÍSTICAS GENERALES:\n";
        resultado += "Total boletas 3D vendidas: " + boletas3D + "\n";
        resultado += "Total boletas 35mm vendidas: " + boletas35mm + "\n";
        resultado += "Total general de boletas: " + (boletas3D + boletas35mm);

        JOptionPane.showMessageDialog(null, resultado);
    }

    public static void mostrarDineroRecibidoPorPromotora() {
        if (totalFacturas == 0) {
            JOptionPane.showMessageDialog(null, "No hay ventas registradas.");
            return;
        }

        String resultado = "=== DINERO RECIBIDO POR PROMOTORA ===\n";
        resultado += "Cine Colombia: $" + (int) dineroCineColombia + "\n";
        resultado += "Royal Films: $" + (int) dineroRoyalFilms + "\n";
        resultado += "Total General: $" + (int) (dineroCineColombia + dineroRoyalFilms);

        JOptionPane.showMessageDialog(null, resultado);
    }

    public static void mostrarFuncionMasVendida() {
        if (totalFacturas == 0) {
            JOptionPane.showMessageDialog(null, "No hay ventas registradas.");
            return;
        }

        String resultado = "=== FUNCIÓN MÁS VENDIDA ===\n";
        resultado += "Boletas 3D vendidas: " + boletas3D + "\n";
        resultado += "Boletas 35mm vendidas: " + boletas35mm + "\n\n";

        if (boletas3D > boletas35mm) {
            resultado += "La función MÁS VENDIDA es: 3D\n";
            resultado += "Con " + boletas3D + " boletas vendidas\n";
            resultado += "Diferencia: " + (boletas3D - boletas35mm) + " boletas más que 35mm";
        } else if (boletas35mm > boletas3D) {
            resultado += "La función MÁS VENDIDA es: 35mm\n";
            resultado += "Con " + boletas35mm + " boletas vendidas\n";
            resultado += "Diferencia: " + (boletas35mm - boletas3D) + " boletas más que 3D";
        } else {
            resultado += "Hay EMPATE entre ambos tipos de función\n";
            resultado += "Ambas con " + boletas3D + " boletas vendidas";
        }

        JOptionPane.showMessageDialog(null, resultado);
    }
}
