package com.tuempresa.sistema_inventario.services;

import com.tuempresa.sistema_inventario.dtos.ProductoDTO;
import com.tuempresa.sistema_inventario.models.Categoria;
import com.tuempresa.sistema_inventario.models.Producto;
import com.tuempresa.sistema_inventario.repositorys.CategoriaRepository;
import com.tuempresa.sistema_inventario.repositorys.ProductoRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Service
public class ProductoService {

    private final ProductoRepository productoRepository;
    private final CategoriaRepository categoriaRepository;

    public ProductoService(ProductoRepository productoRepository,
                           CategoriaRepository categoriaRepository) {
        this.productoRepository = productoRepository;
        this.categoriaRepository = categoriaRepository;
    }

    public Page<ProductoDTO> buscar(String nombre, Long categoriaId,
                                    BigDecimal precioMin, BigDecimal precioMax,
                                    int page, int size, String sortBy, String direction) {

        Sort sort = direction.equalsIgnoreCase("desc")? Sort.by(sortBy) : Sort.by(sortBy).ascending();

                Pageable pageable = PageRequest.of(page,size,sort);

                Page <Producto> resultado = productoRepository.buscarConFiltros(
                        nombre, categoriaId, precioMin, precioMax, pageable);

        return resultado.map(ProductoDTO::new);
    }

    public ProductoDTO crear(Long categoriaId, String nombre, String descripcion,
                             BigDecimal precio, Integer stock) {
        Categoria categoria = categoriaRepository.findById(categoriaId)
                .orElseThrow(() -> new RuntimeException("Categoria no encontrada"));

        Producto producto = new Producto();
        producto.setNombre(nombre);
        producto.setDescripcion(descripcion);
        producto.setPrecio(precio);
        producto.setStock(stock);
        producto.setCategoria(categoria);

        return new ProductoDTO(productoRepository.save(producto));
    }

    public void eliminar(Long id) {
        Producto producto = productoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Producto no encontrado"));

        // completar (aplicar el borrado logico: marcar como inactivo y guardar)
        producto.setActivo(false);
        producto.setFechaEliminacion(LocalDateTime.now());
        productoRepository.save(producto);
    }
}