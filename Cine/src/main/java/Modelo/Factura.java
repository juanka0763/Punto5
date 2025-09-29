/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modelo;

/**
 *
 * @author juank
 */
public class Factura {
    private Usuario usuario;
    private String promotora;
    private String tipoFuncion;
    private int cantidadBoletas;
    private int sala;
    private double precioPorBoleta;
    private double totalSinDescuento;
    private double descuento;
    private double totalConDescuento;
    
    public Factura() {}
    
    public Factura(Usuario usuario, String promotora, String tipoFuncion, int cantidadBoletas, int sala) {
        this.usuario = usuario;
        this.promotora = promotora;
        this.tipoFuncion = tipoFuncion;
        this.cantidadBoletas = cantidadBoletas;
        this.sala = sala;
        this.precioPorBoleta = calcularPrecioPorBoleta();
        calcularTotales();
    }
    
    private double calcularPrecioPorBoleta() {
        if (promotora.equals("Cine Colombia")) {
            return tipoFuncion.equals("3D") ? 9500 : 8000;
        } else if (promotora.equals("Royal Films")) {
            return tipoFuncion.equals("3D") ? 8500 : 6500;
        }
        return 0;
    }
    
    private void calcularTotales() {
        totalSinDescuento = precioPorBoleta * cantidadBoletas;

        if (usuario != null && usuario.getTieneTarjeta()) {
            descuento = totalSinDescuento * 0.10;
            totalConDescuento = totalSinDescuento - descuento;
        } else {
            descuento = 0;
            totalConDescuento = totalSinDescuento;
        }
    }

    public Usuario getCliente() {
        return usuario;
    }
    
    public void setCliente(Usuario usuario) {
        this.usuario = usuario;
        calcularTotales();
    }
    
    public String getPromotora() {
        return promotora;
    }
    
    public void setPromotora(String promotora) {
        this.promotora = promotora;
        this.precioPorBoleta = calcularPrecioPorBoleta();
        calcularTotales();
    }
    
    public String getTipoFuncion() {
        return tipoFuncion;
    }
    
    public void setTipoFuncion(String tipoFuncion) {
        this.tipoFuncion = tipoFuncion;
        this.precioPorBoleta = calcularPrecioPorBoleta();
        calcularTotales();
    }
    
    public int getCantidadBoletas() {
        return cantidadBoletas;
    }
    
    public void setCantidadBoletas(int cantidadBoletas) {
        this.cantidadBoletas = cantidadBoletas;
        calcularTotales();
    }
    
    public int getSala() {
        return sala;
    }
    
    public void setSala(int sala) {
        this.sala = sala;
    }
    
    public double getPrecioPorBoleta() {
        return precioPorBoleta;
    }
    
    public double getTotalSinDescuento() {
        return totalSinDescuento;
    }
    
    public double getDescuento() {
        return descuento;
    }
    
    public double getTotalConDescuento() {
        return totalConDescuento;
    }
    

    public String toString() {
        String resultado = "=== FACTURA DE VENTA ===\n";
        resultado += "Cliente: " + usuario.getNombre() + "\n";
        resultado += "Promotora: " + promotora + "\n";
        resultado += "Tipo de Función: " + tipoFuncion + "\n";
        resultado += "Sala: " + sala + "\n";
        resultado += "Cantidad de Boletas: " + cantidadBoletas + "\n";
        resultado += "Precio por boleta: $" + (int)precioPorBoleta + "\n";
        resultado += "Subtotal: $" + (int)totalSinDescuento + "\n";
        if (descuento > 0) {
            resultado += "Descuento (10%): -$" + (int)descuento + "\n";
        }
        resultado += "Total a Pagar: $" + (int)totalConDescuento + "\n";
        resultado += "========================";
        return resultado;
    }
}