package com.tuempresa.sistema_inventario.repositorys;

import com.tuempresa.sistema_inventario.models.Producto;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface ProductoRepository extends JpaRepository<Producto, Long> {

   /* @Query("SELECT p FROM Producto p JOIN FETCH p.categoria WHERE p.activo = true " +
            "AND (:nombre IS NULL OR LOWER(p.nombre) LIKE LOWER(CONCAT('%', :nombre, '%'))) " +
            "AND (:categoriaId IS NULL OR p.categoria.id = :categoriaId) " +
            "AND (:precioMin IS NULL OR p.precio >= :precioMin) " +
            "AND (:precioMax IS NULL OR p.precio <= :precioMax)")
    Page<Producto> buscarConFiltros(
            @Param("nombre") String nombre,
            @Param("categoriaId") Long categoriaId,
            @Param("precioMin") BigDecimal precioMin,
            @Param("precioMax") BigDecimal precioMax,
            Pageable pageable
    );*/


    @Query("""
    SELECT p
    FROM Producto p
    JOIN FETCH p.categoria
    WHERE p.activo = true
    AND (CAST(:nombre AS string) IS NULL OR LOWER(p.nombre) LIKE CONCAT('%', LOWER(CAST(:nombre AS string)), '%'))
    AND (:categoriaId IS NULL OR p.categoria.id = :categoriaId)
    AND (:precioMin IS NULL OR p.precio >= :precioMin)
    AND (:precioMax IS NULL OR p.precio <= :precioMax)
""")
    Page<Producto> buscarConFiltros(
            @Param("nombre") String nombre,
            @Param("categoriaId") Long categoriaId,
            @Param("precioMin") BigDecimal precioMin,
            @Param("precioMax") BigDecimal precioMax,
            Pageable pageable
    );


    @Query("""
            SELECT p FROM Producto p WHERE p.fechaEliminacion <= :fechaEliminacion
            """)
    List<Producto> findProductosEliminados(
            @Param("fechaEliminacion") LocalDateTime fechaEliminacion
    );

}