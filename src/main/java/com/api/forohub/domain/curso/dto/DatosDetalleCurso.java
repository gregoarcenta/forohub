package com.api.forohub.domain.curso.dto;

import com.api.forohub.domain.curso.Categoria;
import com.api.forohub.domain.curso.Curso;

public record DatosDetalleCurso(
        Long id,
        String nombre,
        Categoria categoria
) {
    public DatosDetalleCurso(Curso curso) {
        this(curso.getId(), curso.getNombre(), curso.getCategoria());
    }
}
