package com.api.forohub.domain.topico.dto;

import com.api.forohub.domain.topico.Estado;

public record DatosActualizacionTopico(
        Long id,
        String titulo,
        String mensaje,
        Estado estado
) {
}
