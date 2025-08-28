package co.com.crediya.api.dto;

import java.util.UUID;

public record UsuarioResponse(
        UUID idUsuario,
        String nombre,
        String apellido,
        String email,
        String documentoIdentidad,
        String telefono,
        UUID idRol,
        Double salarioBase
) {
}
