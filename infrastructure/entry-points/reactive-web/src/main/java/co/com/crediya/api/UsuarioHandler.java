package co.com.crediya.api;

import co.com.crediya.api.dto.UsuarioRequest;
import co.com.crediya.api.mapper.UsuarioMapper;
import co.com.crediya.model.usuario.Usuario;
import co.com.crediya.usecase.usuario.UsuarioUseCase;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.server.ServerRequest;
import org.springframework.web.reactive.function.server.ServerResponse;
import reactor.core.publisher.Mono;

@Component
@RequiredArgsConstructor
public class UsuarioHandler {
    private final UsuarioUseCase usuarioUseCase;
    private final UsuarioMapper usuarioMapper;

    public Mono<ServerResponse> registerUsuario(ServerRequest serverRequest) {
        return serverRequest
                .bodyToMono(UsuarioRequest.class)
                .map(usuarioMapper::toModel)
                .flatMap(usuarioUseCase::create)
                .map(usuarioMapper::toResponse)
                .flatMap(reponse -> ServerResponse.status(HttpStatus.CREATED)
                        .contentType(MediaType.APPLICATION_JSON)
                        .bodyValue(reponse))
                .onErrorResume(error -> ServerResponse.status(HttpStatus.BAD_REQUEST).bodyValue(error.getMessage()));
    }
}
