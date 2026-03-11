package com.api.forohub.domain.topico.dto;

import com.api.forohub.domain.curso.dto.DatosDetalleCurso;
import com.api.forohub.domain.topico.Estado;
import com.api.forohub.domain.topico.Topico;
import com.api.forohub.domain.usuario.dto.DatosRespuestaUsuario;

import java.time.LocalDateTime;

public record DatosDetalleTopico(
        Long id,
        String titulo,
        String mensaje,
        LocalDateTime fechaCreacion,
        Estado estado,
        DatosRespuestaUsuario autor,
        DatosDetalleCurso curso
) {
    public DatosDetalleTopico(Topico topico) {
        this(
                topico.getId(),
                topico.getTitulo(),
                topico.getMensaje(),
                topico.getFechaCreacion(),
                topico.getEstado(),
                new DatosRespuestaUsuario(topico.getAutor()),
                new DatosDetalleCurso(topico.getCurso())
        );
    }
}

