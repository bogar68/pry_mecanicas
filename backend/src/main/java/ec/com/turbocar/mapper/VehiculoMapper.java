package ec.com.turbocar.mapper;

import ec.com.turbocar.dto.request.VehiculoRequest;
import ec.com.turbocar.dto.response.VehiculoResponse;
import ec.com.turbocar.entity.Vehiculo;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import org.mapstruct.NullValuePropertyMappingStrategy;

@Mapper(componentModel = "spring", nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
public interface VehiculoMapper {

    @Mapping(target = "cliente", ignore = true)
    Vehiculo toEntity(VehiculoRequest request);

    @Mapping(target = "clienteId", source = "cliente.id")
    @Mapping(target = "clienteNombreCompleto", expression = "java(entity.getCliente() != null ? entity.getCliente().getNombres() + \" \" + entity.getCliente().getApellidos() : null)")
    VehiculoResponse toResponse(Vehiculo entity);

    @Mapping(target = "cliente", ignore = true)
    void updateEntityFromRequest(VehiculoRequest request, @MappingTarget Vehiculo entity);
}
