package co.com.crediya.model.usuario.gateways;

import co.com.crediya.model.usuario.Usuario;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.util.UUID;

public interface UsuarioRepository {
    Mono<Boolean> existsByEmail(String email);
    Mono<Usuario> create(Usuario usuario);

}
