package co.com.crediya.r2dbc.usuario;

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
@Table("usuario")
public class UsuarioEntity {
    @Id
    @Column("id_usuario")
    private UUID idUsuario;
    @Column("nombre")
    private String nombre;
    @Column("apellido")
    private String apellido;
    @Column("email")
    private String email;
    @Column("documento_identidad")
    private String documentoIdentidad;
    @Column("telefono")
    private String telefono;
    @Column("id_rol")
    private UUID idRol;
    @Column("salario_base")
    private Double salarioBase;
}
