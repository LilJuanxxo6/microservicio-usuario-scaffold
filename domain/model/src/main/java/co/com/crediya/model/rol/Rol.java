package co.com.crediya.model.rol;
import lombok.*;

import java.util.UUID;


@Data
@Builder(toBuilder = true)
@AllArgsConstructor
@NoArgsConstructor
public class Rol {
    private UUID idRol;
    private String nombre;
    private String descripcion;
}
