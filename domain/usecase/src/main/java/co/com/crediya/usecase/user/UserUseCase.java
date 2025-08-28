package co.com.crediya.usecase.user;

import java.math.BigDecimal;
import java.util.regex.Pattern;

import co.com.crediya.model.usuario.Usuario;
import co.com.crediya.model.usuario.gateways.UsuarioRepository;
import lombok.RequiredArgsConstructor;
import reactor.core.publisher.Mono;

@RequiredArgsConstructor
public class UserUseCase {

    private final UsuarioRepository usuarioRepository;
    private static final Pattern EMAIL_PATTERN = Pattern.compile("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$");
    private static final BigDecimal MIN_SALARY = BigDecimal.ZERO;
    private static final BigDecimal MAX_SALARY = new BigDecimal("15000000");

    /**
     * Registers a new user in the system
     * 
     * @param usuario the user to register
     * @return Mono<Usuario> the registered user
     */
    public Mono<Usuario> registerUser(Usuario usuario) {
        return validateUser(usuario)
                .then(checkEmailNotExists(usuario.getEmail()))
                .then(saveUser(usuario));
    }

    /**
     * Validates user data according to business rules
     * 
     * @param usuario the user to validate
     * @return Mono<Void> completes if validation passes, error otherwise
     */
    private Mono<Void> validateUser(Usuario usuario) {
        if (isNullOrEmpty(usuario.getNombre())) {
            return Mono.error(new IllegalArgumentException("Nombre cannot be null or empty"));
        }
        if (isNullOrEmpty(usuario.getApellido())) {
            return Mono.error(new IllegalArgumentException("Apellido cannot be null or empty"));
        }
        if (isNullOrEmpty(usuario.getEmail())) {
            return Mono.error(new IllegalArgumentException("Email cannot be null or empty"));
        }
        if (usuario.getSalario() == null) {
            return Mono.error(new IllegalArgumentException("Salario cannot be null"));
        }
        if (!EMAIL_PATTERN.matcher(usuario.getEmail()).matches()) {
            return Mono.error(new IllegalArgumentException("Invalid email format"));
        }
        if (usuario.getSalario().compareTo(MIN_SALARY) < 0 ||
                usuario.getSalario().compareTo(MAX_SALARY) > 0) {
            return Mono.error(new IllegalArgumentException("Salario must be between 0 and 15,000,000"));
        }
        return Mono.empty();
    }

    /**
     * Checks if email already exists in the system
     * 
     * @param email the email to check
     * @return Mono<Void> completes if email doesn't exist, error otherwise
     */
    private Mono<Void> checkEmailNotExists(String email) {
        return usuarioRepository.existsByEmail(email)
                .flatMap(exists -> {
                    if (exists) {
                        return Mono.error(new IllegalArgumentException("Email already registered"));
                    }
                    return Mono.empty();
                });
    }

    /**
     * Saves the user to the repository
     * 
     * @param usuario the user to save
     * @return Mono<Usuario> the saved user
     */
    private Mono<Usuario> saveUser(Usuario usuario) {
        return usuarioRepository.save(usuario);
    }

    /**
     * Utility method to check if string is null or empty
     * 
     * @param str the string to check
     * @return true if string is null or empty
     */
    private boolean isNullOrEmpty(String str) {
        return str == null || str.trim().isEmpty();
    }
}
