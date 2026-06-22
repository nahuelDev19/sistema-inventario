package com.tuempresa.sistema_inventario.controllers;

import com.tuempresa.sistema_inventario.dtos.CategoriaDTO;
import com.tuempresa.sistema_inventario.dtos.CategoriaRequest;
import com.tuempresa.sistema_inventario.models.Categoria;
import com.tuempresa.sistema_inventario.repositorys.CategoriaRepository;
import com.tuempresa.sistema_inventario.services.CategoriaService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RequiredArgsConstructor
@RestController
@RequestMapping("/api/categorias")
public class CategoriaController {

    private final CategoriaService categoriaService;

    @GetMapping
    public ResponseEntity<List<CategoriaDTO>> obtenerTodas() {
        return ResponseEntity.ok(categoriaService.findAll());
    }

    @PostMapping
    public ResponseEntity<CategoriaDTO> crear(@Valid @RequestBody CategoriaRequest categoria) {
        return ResponseEntity.status(HttpStatus.CREATED).body(categoriaService.save(categoria));
    }
}
/*
-CategoriaControllere usa el CategoriaRepository directo desde el controller (sin service, sin DTO)
 y devuelve la entidad Categoria cruda, debería retornar un CategoriaDTO(para la response).
El resto del proyecto sí usa service + DTO. Modifica eso para que quede consistente: CategoriaService + CategoriaDTO.
Además el POST devuelve 200 OK cuando al crear debería ser 201 CREATED, y no valida nada (@RequestBody sin @Valid)


-Elimina el código comentado de todos lados, ya no nos sirve,
 también cualquier comentario redundante que describa qué hace algo que por el nombre ya es obvio qué hace,
 son muy chatgpt ese tipo de comentarios

-Después inventate un nombre para la empresa o motivo de app así sustituís el nombre del package  com.tuempresa

-Investiga cual debe ser la estructura estandar de un readme y creá un readme donde detalles:
 qué hace, stack, cómo levantarlo, y la lista de endpoints

-En el readme aclará que el tiempo del borrado permanente que hace el cron es a propósito o cambiá el tiempo a 2 años
 y explicá igualmente el motivo de la tarea cron( esto lo dejo a tu criterio )

-Después investigá Logger log = LoggerFactory.getLogger(TareaProgramada.class);
 y usalo para tu cron en lugar de System.out.println. Es más profesional para entornos reales
 donde el proyecto ya está en prod para identificar mejor los logs
*/