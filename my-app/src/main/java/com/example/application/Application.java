package com.example.application;

import com.vaadin.flow.component.dependency.StyleSheet;
import com.vaadin.flow.component.page.AppShellConfigurator;
import com.vaadin.flow.theme.Theme;
import com.vaadin.flow.theme.lumo.Lumo;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
// Marca la aplicación como Spring Boot
@StyleSheet(Lumo.STYLESHEET)
@StyleSheet("styles.css")
// Aplica estilos
@Theme(value = "my-app")
// Define el tema
public class Application implements AppShellConfigurator {

    public static void main(String[] args) {
        SpringApplication.run(Application.class, args);
        // Inicia la aplicación
    }
}