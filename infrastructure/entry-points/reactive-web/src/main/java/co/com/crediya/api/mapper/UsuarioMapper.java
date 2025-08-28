package co.com.crediya.api.mapper;

import co.com.crediya.api.dto.UsuarioRequest;
import co.com.crediya.api.dto.UsuarioResponse;
import co.com.crediya.model.usuario.Usuario;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface UsuarioMapper {


    @Mapping(target = "idUsuario", ignore = true)
    Usuario toModel(UsuarioRequest usuarioRequest);

    UsuarioResponse toResponse(Usuario usuario);
}
