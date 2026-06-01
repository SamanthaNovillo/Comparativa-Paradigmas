package ecu.edu.ec.comparativa.repository;

import ecu.edu.ec.comparativa.entity.HardwareEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface HardwareRepository extends JpaRepository<HardwareEntity, Long>{
}