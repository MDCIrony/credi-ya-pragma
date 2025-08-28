package co.com.crediya.r2dbc.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Table;

import java.math.BigDecimal;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Table("usuario")
public class UsuarioEntity {

    @Id
    private Long id;
    private String nombre;
    private String apellido;
    private String email;
    private String documento_identidad;
    private String telefono;
    private Integer id_rol;
    private BigDecimal salario;
}
