package com.mycompany.tinasdreamswoven.controller;

import com.mycompany.tinasdreamswoven.model.Producto;
import com.mycompany.tinasdreamswoven.service.ProductoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

/**
 * Controlador del módulo Producto
 * Simula la capa web o móvil
 */
@Component
public class ProductoController {

    @Autowired
    private ProductoService productoService;

    public void mostrarProducto() {
        Producto producto = productoService.registrarProducto();
        System.out.println("Producto: " + producto.getNombre());
        System.out.println("Precio: $" + producto.getPrecio());
    }
}