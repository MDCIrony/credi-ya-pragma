package co.com.crediya.api.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class UsuarioResponseDTO {
    private String nombre;
    private String apellido;
    private String email;
    private String documento_identidad;
    private String telefono;
    private Integer id_rol;
    private BigDecimal salario;
}
