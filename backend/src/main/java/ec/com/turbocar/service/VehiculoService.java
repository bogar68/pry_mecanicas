package ec.com.turbocar.service;

import ec.com.turbocar.dto.request.VehiculoRequest;
import ec.com.turbocar.dto.response.PageResponse;
import ec.com.turbocar.dto.response.VehiculoResponse;
import org.springframework.data.domain.Pageable;

public interface VehiculoService {

    VehiculoResponse crear(VehiculoRequest request);

    VehiculoResponse actualizar(Long id, VehiculoRequest request);

    void eliminar(Long id);

    VehiculoResponse obtenerPorId(Long id);

    PageResponse<VehiculoResponse> listar(String search, Pageable pageable);
}
