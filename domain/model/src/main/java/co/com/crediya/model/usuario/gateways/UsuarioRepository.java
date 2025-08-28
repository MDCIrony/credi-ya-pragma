package co.com.crediya.model.usuario.gateways;

import co.com.crediya.model.usuario.Usuario;
import reactor.core.publisher.Mono;

public interface UsuarioRepository {
    /**
     * Save a new user in the repository
     * 
     * @param usuario the user to save
     * @return Mono<Usuario> the saved user
     */
    Mono<Usuario> save(Usuario usuario);

    /**
     * Check if an email already exists in the repository
     * 
     * @param email the email to check
     * @return Mono<Boolean> true if email exists, false otherwise
     */
    Mono<Boolean> existsByEmail(String email);
}
