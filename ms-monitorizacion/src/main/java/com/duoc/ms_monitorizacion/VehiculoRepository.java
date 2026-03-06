package com.duoc.ms_monitorizacion;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import java.util.List;

public interface VehiculoRepository extends JpaRepository<VehiculoEntity, Long> {
    @Query("SELECT v.topicoOrigen, COUNT(v) FROM VehiculoEntity v GROUP BY v.topicoOrigen")
    List<Object[]> obtenerResumenDiario();
}