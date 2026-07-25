package ec.com.turbocar.dto.request;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ClienteRequest {

    @NotBlank(message = "El tipo de identificacion es obligatorio")
    @Pattern(regexp = "CEDULA|RUC|PASAPORTE", message = "Tipo de identificacion invalido")
    private String tipoIdentificacion;

    @NotBlank(message = "El numero de identificacion es obligatorio")
    @Size(min = 5, max = 20, message = "El numero de identificacion debe tener entre 5 y 20 caracteres")
    private String numeroIdentificacion;

    @NotBlank(message = "Los nombres son obligatorios")
    @Size(max = 100)
    private String nombres;

    @NotBlank(message = "Los apellidos son obligatorios")
    @Size(max = 100)
    private String apellidos;

    @Size(max = 20)
    private String telefono;

    @Email(message = "El email no tiene un formato valido")
    @Size(max = 100)
    private String email;

    @Size(max = 200)
    private String direccion;

    private String estado;

}
