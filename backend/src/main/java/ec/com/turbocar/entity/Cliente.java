package ec.com.turbocar.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(name = "cliente", uniqueConstraints = {
        @UniqueConstraint(name = "uk_cliente_identificacion", columnNames = "numero_identificacion")
})
public class Cliente extends BaseEntity {

    @Column(name = "tipo_identificacion", length = 20, nullable = false)
    private String tipoIdentificacion;

    @Column(name = "numero_identificacion", length = 20, nullable = false)
    private String numeroIdentificacion;

    @Column(name = "nombres", length = 100, nullable = false)
    private String nombres;

    @Column(name = "apellidos", length = 100, nullable = false)
    private String apellidos;

    @Column(name = "telefono", length = 20)
    private String telefono;

    @Column(name = "email", length = 100)
    private String email;

    @Column(name = "direccion", length = 200)
    private String direccion;
}
