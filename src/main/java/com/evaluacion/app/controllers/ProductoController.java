package com.evaluacion.app.controllers;

import com.evaluacion.app.model.Producto;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class ProductoController {

    @GetMapping("/")
    public String inicio() {
        return "redirect:/ver-producto";
    }

    @GetMapping("/ver-producto")
    public String verProducto(Model model) {

        Producto producto = new Producto(
                1,
                "Laptop ASUS",
                "Tecnología",
                10,
                850.50
        );

        model.addAttribute("item", producto);

        return "detalleProducto";
    }
}
