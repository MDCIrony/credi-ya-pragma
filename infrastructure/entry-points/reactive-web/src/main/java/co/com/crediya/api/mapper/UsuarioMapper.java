package co.com.crediya.api.mapper;

import co.com.crediya.api.dto.UsuarioRequestDTO;
import co.com.crediya.api.dto.UsuarioResponseDTO;
import co.com.crediya.model.usuario.Usuario;

public class UsuarioMapper {

    /**
     * Converts UsuarioRequestDTO to Usuario model
     * 
     * @param requestDTO the request DTO
     * @return Usuario model
     */
    public static Usuario toModel(UsuarioRequestDTO requestDTO) {
        return Usuario.builder()
                .nombre(requestDTO.getNombre())
                .apellido(requestDTO.getApellido())
                .email(requestDTO.getEmail())
                .documento_identidad(requestDTO.getDocumento_identidad())
                .telefono(requestDTO.getTelefono())
                .id_rol(requestDTO.getId_rol())
                .salario(requestDTO.getSalario())
                .build();
    }

    /**
     * Converts Usuario model to UsuarioResponseDTO
     * 
     * @param usuario the user model
     * @return UsuarioResponseDTO
     */
    public static UsuarioResponseDTO toResponseDTO(Usuario usuario) {
        return UsuarioResponseDTO.builder()
                .nombre(usuario.getNombre())
                .apellido(usuario.getApellido())
                .email(usuario.getEmail())
                .documento_identidad(usuario.getDocumento_identidad())
                .telefono(usuario.getTelefono())
                .id_rol(usuario.getId_rol())
                .salario(usuario.getSalario())
                .build();
    }
}
