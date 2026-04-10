package com.example.application.views;

public class Juego implements Comprable {
// Clase base que implementa la interfaz

    private String nombre;
    private double precio;
    // Atributos privados (encapsulamiento)

    public Juego() {}
    // Constructor vacío

    public Juego(String nombre, double precio) {
        this.nombre = nombre;
        this.precio = precio;
    }
    // Constructor con parámetros

    @Override
    public String comprar() {
        return "Compra realizada";
    }
    // Método de la interfaz

public String mostrarInfo() {
    if (precio == 0) {
        return "Gratis";
    }
    return "$" + String.format("%,.0f", precio);
}
    // Muestra el nombre y precio

    public String mostrarInfo(boolean conDescuento) {
        if (conDescuento) {
            double descuento = precio * 0.9;
            return nombre + " - $" + String.format("%,.0f", descuento);
        }
        return mostrarInfo();
    }

    // Sobrecarga de método

    public String getNombre() { return nombre; }
    public double getPrecio() { return precio; }
    // Getters para acceder a los datos
}