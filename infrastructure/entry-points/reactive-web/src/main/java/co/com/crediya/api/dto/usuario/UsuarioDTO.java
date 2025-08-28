package co.com.crediya.api.dto.usuario;

import lombok.Data;

import java.util.UUID;

@Data
public class UsuarioDTO {
    private UUID idUsuario;
    private String nombre;
    private String apellido;
    private String email;
    private String documentoIdentidad;
    private String telefono;
    private UUID idRol;
    private Long salarioBase;
}
