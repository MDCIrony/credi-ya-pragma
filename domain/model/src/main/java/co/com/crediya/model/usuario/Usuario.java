package co.com.crediya.model.usuario;
import java.math.BigDecimal;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder(toBuilder = true)
public class Usuario {
    private String nombre;
    private String apellido;
    private String email;
    private String documento_identidad;
    private String telefono;
    private Integer id_rol;
    private BigDecimal salario;
}
