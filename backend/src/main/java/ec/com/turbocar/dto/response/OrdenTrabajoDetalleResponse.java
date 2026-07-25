package ec.com.turbocar.dto.response;

import io.swagger.v3.oas.annotations.media.Schema;

import java.math.BigDecimal;

@Schema(description = "Respuesta de Detalle de Orden de Trabajo")
public class OrdenTrabajoDetalleResponse {

    @Schema(description = "Identificador único del detalle")
    private Long id;
    @Schema(description = "Descripción del trabajo o material")
    private String descripcion;
    @Schema(description = "Cantidad")
    private Integer cantidad;
    @Schema(description = "Precio unitario")
    private BigDecimal precioUnitario;
    @Schema(description = "Subtotal (cantidad x precio unitario)")
    private BigDecimal subtotal;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public Integer getCantidad() {
        return cantidad;
    }

    public void setCantidad(Integer cantidad) {
        this.cantidad = cantidad;
    }

    public BigDecimal getPrecioUnitario() {
        return precioUnitario;
    }

    public void setPrecioUnitario(BigDecimal precioUnitario) {
        this.precioUnitario = precioUnitario;
    }

    public BigDecimal getSubtotal() {
        return subtotal;
    }

    public void setSubtotal(BigDecimal subtotal) {
        this.subtotal = subtotal;
    }
}
