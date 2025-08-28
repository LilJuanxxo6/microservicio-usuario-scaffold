package co.com.crediya.api.dto.rol;

import lombok.Data;

import java.util.UUID;

@Data
public class RolDTO {
    private UUID idRol;
    private String nombre;
    private String descripcion;
}
