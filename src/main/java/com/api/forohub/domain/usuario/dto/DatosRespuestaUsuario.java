package com.api.forohub.domain.usuario.dto;

import com.api.forohub.domain.usuario.Rol;
import com.api.forohub.domain.usuario.Usuario;

public record DatosRespuestaUsuario(
        Long id,
        String nombre,
        String email,
        Rol rol
) {
    public DatosRespuestaUsuario(Usuario usuario) {
        this(usuario.getId(), usuario.getNombre(), usuario.getEmail(), usuario.getRol());
    }
}
