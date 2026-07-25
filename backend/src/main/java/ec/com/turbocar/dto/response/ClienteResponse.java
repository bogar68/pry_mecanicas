package ec.com.turbocar.dto.response;

import io.swagger.v3.oas.annotations.media.Schema;

import java.time.LocalDateTime;

@Schema(description = "Respuesta de Cliente")
public class ClienteResponse {

    @Schema(description = "Identificador único del cliente")
    private Long id;
    @Schema(description = "Tipo de identificación (RUC, CI, etc)")
    private String tipoIdentificacion;
    @Schema(description = "Número de identificación")
    private String numeroIdentificacion;
    @Schema(description = "Nombres del cliente")
    private String nombres;
    @Schema(description = "Apellidos del cliente")
    private String apellidos;
    @Schema(description = "Teléfono de contacto")
    private String telefono;
    @Schema(description = "Email del cliente")
    private String email;
    @Schema(description = "Dirección del cliente")
    private String direccion;
    @Schema(description = "Estado (ACTIVO/INACTIVO)")
    private String estado;
    @Schema(description = "Fecha de creación del registro")
    private LocalDateTime fechaCreacion;
    @Schema(description = "Usuario que creó el registro")
    private String usuarioCreacion;
    @Schema(description = "Fecha de última modificación")
    private LocalDateTime fechaModificacion;
    @Schema(description = "Usuario que modificó el registro")
    private String usuarioModificacion;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTipoIdentificacion() {
        return tipoIdentificacion;
    }

    public void setTipoIdentificacion(String tipoIdentificacion) {
        this.tipoIdentificacion = tipoIdentificacion;
    }

    public String getNumeroIdentificacion() {
        return numeroIdentificacion;
    }

    public void setNumeroIdentificacion(String numeroIdentificacion) {
        this.numeroIdentificacion = numeroIdentificacion;
    }

    public String getNombres() {
        return nombres;
    }

    public void setNombres(String nombres) {
        this.nombres = nombres;
    }

    public String getApellidos() {
        return apellidos;
    }

    public void setApellidos(String apellidos) {
        this.apellidos = apellidos;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public LocalDateTime getFechaCreacion() {
        return fechaCreacion;
    }

    public void setFechaCreacion(LocalDateTime fechaCreacion) {
        this.fechaCreacion = fechaCreacion;
    }

    public String getUsuarioCreacion() {
        return usuarioCreacion;
    }

    public void setUsuarioCreacion(String usuarioCreacion) {
        this.usuarioCreacion = usuarioCreacion;
    }

    public LocalDateTime getFechaModificacion() {
        return fechaModificacion;
    }

    public void setFechaModificacion(LocalDateTime fechaModificacion) {
        this.fechaModificacion = fechaModificacion;
    }

    public String getUsuarioModificacion() {
        return usuarioModificacion;
    }

    public void setUsuarioModificacion(String usuarioModificacion) {
        this.usuarioModificacion = usuarioModificacion;
    }
}
