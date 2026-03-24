package com.daw.productos_deportivos_v1.controller;

import com.daw.productos_deportivos_v1.dto.ProductoListDTO;
import com.daw.productos_deportivos_v1.service.ProductoService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/productos")
public class ProductosController {

    private final ProductoService productoService;

    public ProductosController(ProductoService productoService) {
        this.productoService = productoService;
    }

    @GetMapping
    public List<ProductoListDTO> listarProductos() {
        return productoService.listarProductos();
    }
}
