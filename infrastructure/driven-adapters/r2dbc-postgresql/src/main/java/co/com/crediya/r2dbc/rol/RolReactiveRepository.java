package co.com.crediya.r2dbc.rol;

import co.com.crediya.model.rol.Rol;
import org.springframework.data.repository.query.ReactiveQueryByExampleExecutor;
import org.springframework.data.repository.reactive.ReactiveCrudRepository;
import reactor.core.publisher.Mono;

import java.util.UUID;

// TODO: This file is just an example, you should delete or modify it
public interface RolReactiveRepository extends ReactiveCrudRepository<RolEntity, UUID>, ReactiveQueryByExampleExecutor<RolEntity> {
}
