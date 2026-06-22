package com.tuempresa.sistema_inventario.services;

import com.tuempresa.sistema_inventario.dtos.CategoriaDTO;
import com.tuempresa.sistema_inventario.dtos.CategoriaRequest;
import com.tuempresa.sistema_inventario.models.Categoria;
import com.tuempresa.sistema_inventario.repositorys.CategoriaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CategoriaService {

    private final CategoriaRepository categoriaRepository;

    public List<CategoriaDTO> findAll(){

        return categoriaRepository.findAll().stream().map(this::convertirCatDTO).toList();
    }

    public CategoriaDTO save(CategoriaRequest categoria){
         Categoria categoria1  = new Categoria();
         categoria1.setNombre(categoria.getNombre());
         categoriaRepository.save(categoria1);
        return new CategoriaDTO( categoria1.getNombre() );
    }

    private CategoriaDTO convertirCatDTO(Categoria categoria){
        return new CategoriaDTO(categoria.getNombre());
    }
}
