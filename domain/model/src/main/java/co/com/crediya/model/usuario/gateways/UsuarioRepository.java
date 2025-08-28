package co.com.crediya.model.usuario.gateways;

import co.com.crediya.model.usuario.Usuario;
import reactor.core.publisher.Mono;

public interface UsuarioRepository {
    Mono<Boolean> existsByEmail(String email);
    Mono<Usuario> create(Usuario usuario);
    Mono<Boolean> existsByDocumentoIdentidad(String documentoIdentidad);

}
