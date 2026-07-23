package ec.com.turbocar.repository;

import ec.com.turbocar.entity.HistorialVehiculo;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;

@Repository
public interface HistorialVehiculoRepository extends JpaRepository<HistorialVehiculo, Long>,
        JpaSpecificationExecutor<HistorialVehiculo> {
}
