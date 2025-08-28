package co.com.crediya.api.mapper.concrete;

import co.com.crediya.api.dto.usuario.UsuarioDTO;
import co.com.crediya.model.rol.Rol;
import co.com.crediya.model.usuario.Usuario;
import org.mapstruct.Mapper;
import org.mapstruct.Named;
import co.com.crediya.api.mapper.MapperEntity;

import java.util.UUID;

@Mapper(componentModel = "spring")
public interface IUsuarioMapperEntity extends MapperEntity<UsuarioDTO, Usuario> {

    @Override
    Usuario toDomain(UsuarioDTO dto);

    @Override
    UsuarioDTO toDto(Usuario domain);

    /** Convierte un UUID en un objeto Rol sólo con el id. */
    @Named("uuidToRol")
    default Rol uuidToRol(UUID id) {
        return new Rol(id, null, null);
    }

    /** Extrae el id de un Rol para persistirlo. */
    @Named("rolToUuid")
    default UUID rolToUuid(Rol rol) {
        return rol.getIdRol();
    }
}
