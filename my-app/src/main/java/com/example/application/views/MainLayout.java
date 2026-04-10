package com.example.application.views;
// Define el paquete donde está la clase

import com.vaadin.flow.component.applayout.AppLayout;
import com.vaadin.flow.component.applayout.DrawerToggle;
import com.vaadin.flow.component.html.Footer;
import com.vaadin.flow.component.html.H1;
import com.vaadin.flow.component.html.Header;
import com.vaadin.flow.component.html.Span;
import com.vaadin.flow.component.icon.SvgIcon;
import com.vaadin.flow.component.orderedlayout.Scroller;
import com.vaadin.flow.component.sidenav.SideNav;
import com.vaadin.flow.component.sidenav.SideNavItem;
import com.vaadin.flow.router.AfterNavigationEvent;
import com.vaadin.flow.router.AfterNavigationObserver;
import com.vaadin.flow.router.Layout;
import com.vaadin.flow.server.auth.AnonymousAllowed;
import com.vaadin.flow.server.menu.MenuConfiguration;
import com.vaadin.flow.server.menu.MenuEntry;
import com.vaadin.flow.theme.lumo.LumoUtility;
import java.util.List;

@Layout
// Indica que esta clase es un layout principal

@AnonymousAllowed
// Permite acceder sin iniciar sesión
public class MainLayout extends AppLayout implements AfterNavigationObserver {

    private H1 viewTitle;
    // Título que cambia según la vista

    public MainLayout() {
        setPrimarySection(Section.DRAWER);
        // Define que el menú será lateral

        addDrawerContent();
        // Agrega el contenido del menú lateral

        addHeaderContent();
        // Agrega el encabezado superior
    }

    private void addHeaderContent() {
        DrawerToggle toggle = new DrawerToggle();
        // Botón para abrir/cerrar el menú

        toggle.setAriaLabel("Menu toggle");
        // Texto accesible para el botón

        viewTitle = new H1();
        // Crea el título

        viewTitle.addClassNames(
            LumoUtility.FontSize.LARGE, 
            LumoUtility.Margin.NONE
        );
        // Estilos del título

        addToNavbar(true, toggle, viewTitle);
        // Agrega el botón y el título al header
    }

    private void addDrawerContent() {
        Span appName = new Span("My App");
        // Nombre de la aplicación

        appName.addClassNames(
            LumoUtility.FontWeight.SEMIBOLD, 
            LumoUtility.FontSize.LARGE
        );
        // Estilos del nombre

        Header header = new Header(appName);
        // Contenedor del título del menú

        Scroller scroller = new Scroller(createNavigation());
        // Permite scroll en el menú lateral

        addToDrawer(header, scroller, createFooter());
        // Agrega header, menú y footer al drawer
    }

    private SideNav createNavigation() {
        SideNav nav = new SideNav();
        // Contenedor del menú de navegación

        List<MenuEntry> menuEntries = MenuConfiguration.getMenuEntries();
        // Obtiene las rutas registradas

        menuEntries.forEach(entry -> {
            if (entry.icon() != null) {
                nav.addItem(
                    new SideNavItem(
                        entry.title(), 
                        entry.path(), 
                        new SvgIcon(entry.icon())
                    )
                );
                // Agrega opción con ícono
            } else {
                nav.addItem(
                    new SideNavItem(entry.title(), entry.path())
                );
                // Agrega opción sin ícono
            }
        });

        return nav;
        // Retorna el menú
    }

    private Footer createFooter() {
        Footer layout = new Footer();
        // Crea el pie de página

        return layout;
    }

    @Override
    public void afterNavigation(AfterNavigationEvent event) {
        viewTitle.setText(getCurrentPageTitle());
        // Cambia el título según la vista actual
    }

    private String getCurrentPageTitle() {
        return MenuConfiguration
                .getPageHeader(getContent())
                .orElse("");
        // Obtiene el título de la vista actual
    }
}