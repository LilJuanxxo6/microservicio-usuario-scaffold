package co.com.crediya.r2dbc.rol;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Column;
import org.springframework.data.relational.core.mapping.Table;

import java.util.UUID;

@Data
@Builder(toBuilder = true)
@NoArgsConstructor
@AllArgsConstructor
@Table("rol")
public class RolEntity {
    @Id
    @Column("id_rol")
    private UUID idRol;
    @Column("nombre")
    private String nombre;
    @Column("descripcion")
    private String descripcion;
}
