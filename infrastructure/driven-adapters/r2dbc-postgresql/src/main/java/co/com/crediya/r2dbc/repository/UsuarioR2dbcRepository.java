package co.com.crediya.r2dbc.repository;

import co.com.crediya.r2dbc.entity.UsuarioEntity;
import org.springframework.data.repository.query.ReactiveQueryByExampleExecutor;
import org.springframework.data.repository.reactive.ReactiveCrudRepository;
import org.springframework.stereotype.Repository;
import reactor.core.publisher.Mono;

@Repository
public interface UsuarioR2dbcRepository extends ReactiveCrudRepository<UsuarioEntity, Long>, ReactiveQueryByExampleExecutor<UsuarioEntity> {
    /**
     * Check if a user exists by email
     * 
     * @param email the email to check
     * @return Mono<Boolean> true if exists, false otherwise
     */
    Mono<Boolean> existsByEmail(String email);
}
