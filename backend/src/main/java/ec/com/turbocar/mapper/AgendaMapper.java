package ec.com.turbocar.mapper;

import ec.com.turbocar.dto.request.AgendaRequest;
import ec.com.turbocar.dto.response.AgendaResponse;
import ec.com.turbocar.entity.Agenda;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import org.mapstruct.NullValuePropertyMappingStrategy;

@Mapper(componentModel = "spring", nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
public interface AgendaMapper {

    @Mapping(target = "cliente", ignore = true)
    @Mapping(target = "vehiculo", ignore = true)
    Agenda toEntity(AgendaRequest request);

    @Mapping(target = "clienteId", source = "cliente.id")
    @Mapping(target = "clienteNombreCompleto", expression = "java(entity.getCliente() != null ? entity.getCliente().getNombres() + \" \" + entity.getCliente().getApellidos() : null)")
    @Mapping(target = "vehiculoId", source = "vehiculo.id")
    @Mapping(target = "vehiculoPlaca", source = "vehiculo.placa")
    AgendaResponse toResponse(Agenda entity);

    @Mapping(target = "cliente", ignore = true)
    @Mapping(target = "vehiculo", ignore = true)
    void updateEntityFromRequest(AgendaRequest request, @MappingTarget Agenda entity);
}
