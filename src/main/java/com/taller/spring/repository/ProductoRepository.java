package com.taller.spring.repository;

import com.taller.spring.entity.Producto;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 * Repositorio para la entidad Producto.
 * Spring Data JPA genera la implementacion automaticamente.
 * Las consultas parametrizadas previenen SQL Injection.
 */
@Repository
public interface ProductoRepository extends JpaRepository<Producto, Long> {
}
