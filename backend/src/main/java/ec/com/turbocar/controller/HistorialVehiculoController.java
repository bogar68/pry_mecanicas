package ec.com.turbocar.controller;

import ec.com.turbocar.dto.request.HistorialVehiculoRequest;
import ec.com.turbocar.dto.response.HistorialVehiculoResponse;
import ec.com.turbocar.dto.response.PageResponse;
import ec.com.turbocar.service.HistorialVehiculoService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/historial-vehiculos")
@Tag(name = "Historial de Vehiculos", description = "Historial de servicios realizados a un vehiculo")
public class HistorialVehiculoController {

    private final HistorialVehiculoService historialVehiculoService;

    public HistorialVehiculoController(HistorialVehiculoService historialVehiculoService) {
        this.historialVehiculoService = historialVehiculoService;
    }

    @PostMapping
    @Operation(summary = "Registrar un nuevo registro de historial")
    public ResponseEntity<HistorialVehiculoResponse> crear(@Valid @RequestBody HistorialVehiculoRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(historialVehiculoService.crear(request));
    }

    @PutMapping("/{id}")
    @Operation(summary = "Actualizar un registro de historial")
    public ResponseEntity<HistorialVehiculoResponse> actualizar(@PathVariable Long id,
                                                                 @Valid @RequestBody HistorialVehiculoRequest request) {
        return ResponseEntity.ok(historialVehiculoService.actualizar(id, request));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Eliminar (desactivar) un registro de historial")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        historialVehiculoService.eliminar(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/{id}")
    @Operation(summary = "Obtener un registro de historial por id")
    public ResponseEntity<HistorialVehiculoResponse> obtenerPorId(@PathVariable Long id) {
        return ResponseEntity.ok(historialVehiculoService.obtenerPorId(id));
    }

    @GetMapping
    @Operation(summary = "Listar historial con paginacion, orden y filtros dinamicos",
            description = "Ejemplo: /api/v1/historial-vehiculos?search=vehiculo.id:3&page=0&size=10&sort=fechaServicio,desc")
    public ResponseEntity<PageResponse<HistorialVehiculoResponse>> listar(
            @RequestParam(required = false) String search,
            @PageableDefault(size = 10, sort = "id") Pageable pageable) {
        return ResponseEntity.ok(historialVehiculoService.listar(search, pageable));
    }
}
