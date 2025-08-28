package co.com.crediya.model.rol.gateways;

import co.com.crediya.model.rol.Rol;
import reactor.core.publisher.Mono;

import java.util.UUID;

public interface RolRepository {
    Mono<Rol> findById(UUID id);
}
