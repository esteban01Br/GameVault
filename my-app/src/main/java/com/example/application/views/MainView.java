package com.example.application.views;

import com.vaadin.flow.component.html.*;
import com.vaadin.flow.component.icon.Icon;
import com.vaadin.flow.component.icon.VaadinIcon;
import com.vaadin.flow.component.orderedlayout.*;
import com.vaadin.flow.router.Route;
import com.vaadin.flow.component.UI;

import java.util.List;
import java.util.Map;

@Route(value = "", layout = MainLayout.class)
public class MainView extends VerticalLayout {

    public MainView() {

        setSpacing(true);
        setPadding(true);
        setWidthFull();

        getStyle().set("background-color", "#f5f7fa");

        Map<String, List<Juego>> categorias = Map.of(

            "Deportes", List.of(
                new JuegoDeportes("FIFA 24", 299000),
                new JuegoDeportes("NBA 2K24", 249000),
                new JuegoDeportes("eFootball 2024", 0),
                new JuegoDeportes("Madden NFL 24", 279000)
            ),

            "Acción", List.of(
                new JuegoAccion("GTA V", 129000),
                new JuegoAccion("Call of Duty MW3", 349000),
                new JuegoAccion("Red Dead Redemption 2", 189000),
                new JuegoAccion("Cyberpunk 2077", 199000)
            )
        );

        categorias.forEach((categoria, juegos) -> {

            H3 tituloCategoria = new H3(categoria);
            tituloCategoria.getStyle()
                .set("color", "#1a1a1a")
                .set("margin-top", "20px");

            add(tituloCategoria);

            HorizontalLayout fila = new HorizontalLayout();
            fila.setSpacing(true);
            fila.setWidthFull();
            fila.getStyle()
                .set("overflow-x", "auto")
                .set("padding", "10px");

            juegos.forEach(juego -> {

                // Icono según categoría
                Icon icono = categoria.equals("Deportes")
                        ? VaadinIcon.TROPHY.create()
                        : VaadinIcon.GAMEPAD.create();

                icono.setSize("30px");

                // Nombre del juego
                Span nombre = new Span(juego.getNombre());
                nombre.getStyle().set("font-weight", "bold");

                // Precio
                Span precio = new Span( juego.mostrarInfo());
                precio.getStyle().set("color", "gray");

                // Contenedor vertical (contenido de la tarjeta)
                VerticalLayout contenido = new VerticalLayout(icono, nombre, precio);
                contenido.setSpacing(false);
                contenido.setPadding(false);
                contenido.setAlignItems(Alignment.CENTER);

                // Tarjeta
                Div card = new Div(contenido);

                card.setWidth("200px");
                card.setHeight("140px");

                card.getStyle()
                    .set("background-color", "white")
                    .set("border-radius", "15px")
                    .set("box-shadow", "0 4px 12px rgba(0,0,0,0.1)")
                    .set("display", "flex")
                    .set("align-items", "center")
                    .set("justify-content", "center")
                    .set("cursor", "pointer")
                    .set("transition", "0.3s");

                // Hover (efecto al pasar el mouse)
                card.getElement().executeJs(
                    "this.addEventListener('mouseover', () => this.style.transform='scale(1.05)');" +
                    "this.addEventListener('mouseout', () => this.style.transform='scale(1)');"
                );

                // Click (navegación)
                card.addClickListener(e -> {
                    UI.getCurrent().navigate(
                        "detalle/" + juego.getNombre() + "/" + juego.getPrecio()
                    );
                });

                fila.add(card);
            });

            add(fila);
        });
    }
}