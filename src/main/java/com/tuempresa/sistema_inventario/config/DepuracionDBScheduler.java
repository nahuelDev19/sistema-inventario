package com.tuempresa.sistema_inventario.config;

import com.tuempresa.sistema_inventario.models.Producto;
import com.tuempresa.sistema_inventario.repositorys.ProductoRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@Slf4j
@Component
@RequiredArgsConstructor
public class DepuracionDBScheduler {

    private final ProductoRepository productoRepository;

    @Scheduled(cron = "0 */5 * * * *")
    @Transactional
    public void limpiezaDb(){
        log.info("Iniciando job de limpieza de productos eliminados");

        List<Producto> productos = productoRepository.findProductosEliminados(LocalDateTime.now().minusMinutes(5));

        if (productos.isEmpty()) {
            log.info("Job de limpieza finalizado: no se encontraron productos para eliminar");
            return;
        }

        productos.forEach(producto -> {
            try {
                productoRepository.delete(producto);
                log.debug("Producto eliminado - id={}, nombre={}", producto.getId(), producto.getNombre());
            } catch (Exception e) {
                log.error("Error al eliminar producto id={}, nombre={}", producto.getId(), producto.getNombre(), e);
            }
        });

        log.info("Job de limpieza finalizado: {} productos eliminados", productos.size());
    }


}
