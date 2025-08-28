package co.com.crediya.model.usuario;
import co.com.crediya.model.rol.Rol;
import lombok.*;

import java.util.UUID;


@Data
@Builder(toBuilder = true)
@AllArgsConstructor
@NoArgsConstructor
public class Usuario {
    private UUID idUsuario;
    private String nombre;
    private String apellido;
    private String email;
    private String documentoIdentidad;
    private String telefono;
    private UUID idRol;
    private Double salarioBase;
}
