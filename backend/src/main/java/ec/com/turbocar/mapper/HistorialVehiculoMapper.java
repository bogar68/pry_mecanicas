package ec.com.turbocar.mapper;

import ec.com.turbocar.dto.request.HistorialVehiculoRequest;
import ec.com.turbocar.dto.response.HistorialVehiculoResponse;
import ec.com.turbocar.entity.HistorialVehiculo;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import org.mapstruct.NullValuePropertyMappingStrategy;

@Mapper(componentModel = "spring", nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
public interface HistorialVehiculoMapper {

    @Mapping(target = "vehiculo", ignore = true)
    HistorialVehiculo toEntity(HistorialVehiculoRequest request);

    @Mapping(target = "vehiculoId", source = "vehiculo.id")
    @Mapping(target = "vehiculoPlaca", source = "vehiculo.placa")
    HistorialVehiculoResponse toResponse(HistorialVehiculo entity);

    @Mapping(target = "vehiculo", ignore = true)
    void updateEntityFromRequest(HistorialVehiculoRequest request, @MappingTarget HistorialVehiculo entity);
}
