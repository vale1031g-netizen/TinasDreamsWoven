package com.mycompany.tinasdreamswoven.service;

import com.mycompany.tinasdreamswoven.model.Producto;
import org.springframework.stereotype.Service;

/*
 * Servicio de Producto
 * Contiene la lógica de negocio del sistema
 */
@Service
public class ProductoService {

    /*
     * Simula el registro de un producto
     */
    public Producto registrarProducto() {
        return new Producto(1, "Blusa Artesanal", 75000);
    }
}
