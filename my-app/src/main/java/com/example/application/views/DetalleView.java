package com.example.application.views;
// Paquete donde está la vista

import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.html.H2;
import com.vaadin.flow.component.html.Paragraph;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.router.*;
import com.vaadin.flow.component.UI;

@Route(value = "detalle/:nombre/:precio", layout = MainLayout.class)
// Ruta que recibe nombre y precio desde la URL
public class DetalleView extends VerticalLayout implements BeforeEnterObserver {

    private H2 titulo = new H2();
    // Título del juego

    private Paragraph precio = new Paragraph();
    // Texto donde se muestra el precio

    public DetalleView() {

        setSpacing(true);
        // Espacio entre componentes

        setPadding(true);
        // Espacio interno

        setAlignItems(Alignment.CENTER);
        // Centrar elementos

        Button comprar = new Button("Comprar", e -> {
            precio.setText("Compra realizada");
        });
        // Botón que simula la compra

        Button volver = new Button("Volver", e -> {
            UI.getCurrent().navigate("");
        });
        // Botón para regresar a la vista principal

        add(volver, titulo, precio, comprar);
        // Se agregan los componentes a la pantalla
    }

    @Override
    public void beforeEnter(BeforeEnterEvent event) {
        // Se ejecuta antes de entrar a la vista

        String nombre = event.getRouteParameters().get("nombre").orElse("");
        // Obtiene el nombre desde la URL

        String valor = event.getRouteParameters().get("precio").orElse("");
        // Obtiene el precio desde la URL

        titulo.setText(nombre);
        // Muestra el nombre del juego

        if (valor.equals("0")) {
            precio.setText("Precio: Gratis");
        } else {
            precio.setText("Precio: $" + valor);
        }
        // Muestra el precio o "Gratis"
    }
}