/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modelo;

/**
 *
 * @author juank
 */
public class Usuario {

     private String nombre;
    private boolean tieneTarjeta;
    
    public Usuario() {}
    
    public Usuario(String nombre, boolean tieneTarjeta) {
        this.nombre = nombre;
        this.tieneTarjeta = tieneTarjeta;
    }
    
    public String getNombre() {
        return nombre;
    }
    
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
    
    public boolean getTieneTarjeta() {
        return tieneTarjeta;
    }
    
    public void setTieneTarjeta(boolean tieneTarjeta) {
        this.tieneTarjeta = tieneTarjeta;
    }
    

    public String infoUsuario() {
        return "Cliente: " + nombre + ", Tarjeta: " + (tieneTarjeta ? "Sí" : "No");
    }
}
