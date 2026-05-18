package com.evaluacion.app.controllers.rest;

import com.evaluacion.app.model.Producto;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1")
public class ProductoRestController {

    @GetMapping("/productos")
    public Producto obtenerProducto() {

        Producto producto = new Producto(
                1,
                "Laptop ASUS",
                "Tecnología",
                10,
                850.50
        );

        return producto;
    }
}
