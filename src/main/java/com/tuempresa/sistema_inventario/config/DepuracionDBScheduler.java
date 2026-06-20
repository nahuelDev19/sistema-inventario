package com.tuempresa.sistema_inventario.config;

import com.tuempresa.sistema_inventario.models.Producto;
import com.tuempresa.sistema_inventario.repositorys.ProductoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@Component
@RequiredArgsConstructor
public class DepuracionDBScheduler {

    private final ProductoRepository productoRepository;

    @Scheduled(cron = "0 */5 * * * *")
    @Transactional
    public void limpiezaDb(){
        List<Producto> productos= productoRepository.findProductosEliminados( LocalDateTime.now().minusMinutes(5));
        productos.forEach(producto -> {
            //producto.setEliminadoPermanente(true);
            //productoRepository.save(producto);
            productoRepository.delete(producto);
            System.out.println("producto eliminado: "+ producto.getNombre() );
        });
    }


}
