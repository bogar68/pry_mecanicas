package ec.com.turbocar.mapper;

import ec.com.turbocar.dto.request.ClienteRequest;
import ec.com.turbocar.dto.response.ClienteResponse;
import ec.com.turbocar.entity.Cliente;
import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;
import org.mapstruct.NullValuePropertyMappingStrategy;

@Mapper(componentModel = "spring", nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
public interface ClienteMapper {

    Cliente toEntity(ClienteRequest request);

    ClienteResponse toResponse(Cliente entity);

    void updateEntityFromRequest(ClienteRequest request, @MappingTarget Cliente entity);
}
