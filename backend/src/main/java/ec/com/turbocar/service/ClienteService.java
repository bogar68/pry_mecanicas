package ec.com.turbocar.service;

import ec.com.turbocar.dto.request.ClienteRequest;
import ec.com.turbocar.dto.response.ClienteResponse;
import ec.com.turbocar.dto.response.PageResponse;
import org.springframework.data.domain.Pageable;

public interface ClienteService {

    ClienteResponse crear(ClienteRequest request);

    ClienteResponse actualizar(Long id, ClienteRequest request);

    void eliminar(Long id);

    ClienteResponse obtenerPorId(Long id);

    PageResponse<ClienteResponse> listar(String search, Pageable pageable);
}
