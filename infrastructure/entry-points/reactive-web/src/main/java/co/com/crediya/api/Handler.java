package co.com.crediya.api;

import co.com.crediya.api.dto.UsuarioRequestDTO;
import co.com.crediya.api.mapper.UsuarioMapper;
import co.com.crediya.usecase.user.UserUseCase;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.server.ServerRequest;
import org.springframework.web.reactive.function.server.ServerResponse;
import reactor.core.publisher.Mono;

@Component
@RequiredArgsConstructor
@Slf4j
public class Handler {
    private final UserUseCase userUseCase;

    /**
     * Handles user registration requests
     * 
     * @param serverRequest the server request containing user data
     * @return Mono<ServerResponse> the response with registered user or error
     */
    public Mono<ServerResponse> registerUser(ServerRequest serverRequest) {
        log.info("In Handler registerUser");
        return serverRequest.bodyToMono(UsuarioRequestDTO.class)
                .flatMap(requestDTO -> {
                    var usuario = UsuarioMapper.toModel(requestDTO);
                    log.info("Registering user {}", usuario);
                    return userUseCase.registerUser(usuario);
                })
                .map(UsuarioMapper::toResponseDTO)
                .flatMap(responseDTO -> ServerResponse.status(HttpStatus.CREATED)
                        .bodyValue(responseDTO))
                .onErrorResume(IllegalArgumentException.class, ex -> 
                        ServerResponse.badRequest()
                                .bodyValue(ErrorResponse.builder()
                                        .message(ex.getMessage())
                                        .status(HttpStatus.BAD_REQUEST.value())
                                        .build()))
                .onErrorResume(Exception.class, ex -> 
                        ServerResponse.status(HttpStatus.INTERNAL_SERVER_ERROR)
                                .bodyValue(ErrorResponse.builder()
                                        .message("Internal server error")
                                        .status(HttpStatus.INTERNAL_SERVER_ERROR.value())
                                        .build()));
    }

    /**
     * Error response DTO for handling exceptions
     */
    @lombok.Builder
    @lombok.Data
    public static class ErrorResponse {
        private String message;
        private int status;
    }
}
