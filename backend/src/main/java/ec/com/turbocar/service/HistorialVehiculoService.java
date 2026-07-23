package ec.com.turbocar.service;

import ec.com.turbocar.dto.request.HistorialVehiculoRequest;
import ec.com.turbocar.dto.response.HistorialVehiculoResponse;
import ec.com.turbocar.dto.response.PageResponse;
import org.springframework.data.domain.Pageable;

public interface HistorialVehiculoService {

    HistorialVehiculoResponse crear(HistorialVehiculoRequest request);

    HistorialVehiculoResponse actualizar(Long id, HistorialVehiculoRequest request);

    void eliminar(Long id);

    HistorialVehiculoResponse obtenerPorId(Long id);

    PageResponse<HistorialVehiculoResponse> listar(String search, Pageable pageable);
}
