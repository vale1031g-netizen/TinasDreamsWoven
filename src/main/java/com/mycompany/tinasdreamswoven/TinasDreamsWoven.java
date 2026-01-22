package com.mycompany.tinasdreamswoven;

import com.mycompany.tinasdreamswoven.controller.ProductoController;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.context.annotation.ComponentScan;

/**
 * Aplicación Standalone
 * Ejecuta el módulo usando Spring Framework
 */
@ComponentScan("com.mycompany.tinasdreamswoven")
public class TinasDreamsWoven {

    public static void main(String[] args) {

        // Inicializa el contexto de Spring
        AnnotationConfigApplicationContext context =
                new AnnotationConfigApplicationContext(TinasDreamsWoven.class);

        // Ejecuta el controlador
        ProductoController controller =
                context.getBean(ProductoController.class);

        controller.mostrarProducto();

        context.close();
    }
}