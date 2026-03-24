package com.daw.productos_deportivos_v1.service;

import com.daw.productos_deportivos_v1.dto.ProductoListDTO;
import com.daw.productos_deportivos_v1.entity.Producto;
import com.daw.productos_deportivos_v1.repository.ProductoRepository;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class ProductoService {

    private ProductoRepository productoRepository;

    public ProductoService(ProductoRepository productoRepository) {
        this.productoRepository = productoRepository;
    }

    public List<ProductoListDTO> listarProductos() {
        List<Producto> productos = productoRepository.findAll();
        return productos.stream()
                .map(producto -> new ProductoListDTO(
                        producto.getCodigo(),
                        producto.getNombre(),
                        producto.getDescripcion(),
                        producto.getCategoria()
                ))
                .collect(Collectors.toList());
    }
}
