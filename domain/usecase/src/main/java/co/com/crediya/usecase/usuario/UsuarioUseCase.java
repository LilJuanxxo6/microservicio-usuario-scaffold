package co.com.crediya.usecase.usuario;

import co.com.crediya.model.usuario.Usuario;
import co.com.crediya.model.usuario.gateways.UsuarioRepository;
import lombok.RequiredArgsConstructor;
import reactor.core.publisher.Mono;

@RequiredArgsConstructor
public class UsuarioUseCase {
    private final UsuarioRepository usuarioRepository;

    public Mono<Boolean> existsByEmail(String email) {
        return usuarioRepository.existsByEmail(email);
    }

    public Mono<Usuario> create(Usuario usuario) {
        return usuarioRepository.create(usuario);
    }

    public Mono<Boolean> existsByDocumentoIdentidad(String documentoIdentidad) {
        return usuarioRepository.existsByDocumentoIdentidad(documentoIdentidad);
    }
}
