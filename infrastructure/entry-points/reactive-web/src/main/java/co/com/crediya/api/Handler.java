package co.com.crediya.api;

import co.com.crediya.api.dto.usuario.UsuarioDTO;
import co.com.crediya.api.mapper.concrete.IUsuarioMapperEntity;
import co.com.crediya.model.rol.Rol;
import co.com.crediya.model.usuario.Usuario;
import co.com.crediya.usecase.usuario.UsuarioUseCase;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.server.ServerRequest;
import org.springframework.web.reactive.function.server.ServerResponse;
import reactor.core.publisher.Mono;

@Component
@RequiredArgsConstructor
public class Handler {
    private final UsuarioUseCase usuarioUseCase;

    public Mono<ServerResponse> registerUsuario(ServerRequest serverRequest) {
        return serverRequest.bodyToMono(Usuario.class)
                .flatMap(usuarioUseCase::create)
                .flatMap(createdUsuario -> ServerResponse.ok().bodyValue(createdUsuario))
                .onErrorResume(e -> ServerResponse.badRequest().bodyValue("Error: " + e.getMessage()));
    }
}
