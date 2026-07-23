package ec.com.turbocar.mapper;

import ec.com.turbocar.dto.request.OrdenTrabajoDetalleRequest;
import ec.com.turbocar.dto.request.OrdenTrabajoRequest;
import ec.com.turbocar.dto.response.OrdenTrabajoDetalleResponse;
import ec.com.turbocar.dto.response.OrdenTrabajoResponse;
import ec.com.turbocar.entity.OrdenTrabajo;
import ec.com.turbocar.entity.OrdenTrabajoDetalle;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import org.mapstruct.NullValuePropertyMappingStrategy;

import java.util.List;

@Mapper(componentModel = "spring", nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
public interface OrdenTrabajoMapper {

    @Mapping(target = "vehiculo", ignore = true)
    @Mapping(target = "numeroOrden", ignore = true)
    @Mapping(target = "detalles", ignore = true)
    @Mapping(target = "total", ignore = true)
    OrdenTrabajo toEntity(OrdenTrabajoRequest request);

    @Mapping(target = "ordenTrabajo", ignore = true)
    @Mapping(target = "subtotal", ignore = true)
    OrdenTrabajoDetalle toDetalleEntity(OrdenTrabajoDetalleRequest request);

    @Mapping(target = "vehiculoId", source = "vehiculo.id")
    @Mapping(target = "vehiculoPlaca", source = "vehiculo.placa")
    @Mapping(target = "clienteNombreCompleto",
            expression = "java(entity.getVehiculo() != null && entity.getVehiculo().getCliente() != null ? entity.getVehiculo().getCliente().getNombres() + \" \" + entity.getVehiculo().getCliente().getApellidos() : null)")
    OrdenTrabajoResponse toResponse(OrdenTrabajo entity);

    List<OrdenTrabajoDetalleResponse> toDetalleResponseList(List<OrdenTrabajoDetalle> detalles);

    @Mapping(target = "vehiculo", ignore = true)
    @Mapping(target = "numeroOrden", ignore = true)
    @Mapping(target = "detalles", ignore = true)
    @Mapping(target = "total", ignore = true)
    void updateEntityFromRequest(OrdenTrabajoRequest request, @MappingTarget OrdenTrabajo entity);
}
