package com.taller.spring.service;

import com.taller.spring.entity.Producto;
import com.taller.spring.repository.ProductoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * Servicio que contiene la logica de negocio para productos.
 * Utiliza Spring Data JPA a traves del repositorio.
 */
@Service
public class ProductoService {

    private final ProductoRepository productoRepository;

    @Autowired
    public ProductoService(ProductoRepository productoRepository) {
        this.productoRepository = productoRepository;
    }

    /**
     * Lista todos los productos ordenados por ID.
     * @return lista de productos
     */
    public List<Producto> listarTodos() {
        return productoRepository.findAll();
    }

    /**
     * Crea un nuevo producto.
     * @param producto el producto a guardar
     * @return el producto guardado con el ID asignado
     */
    public Producto crear(Producto producto) {
        return productoRepository.save(producto);
    }

    /**
     * Elimina un producto por su ID.
     * @param id el ID del producto a eliminar
     * @return true si se elimino, false si no se encontro
     */
    public boolean eliminar(Long id) {
        if (productoRepository.existsById(id)) {
            productoRepository.deleteById(id);
            return true;
        }
        return false;
    }
}
