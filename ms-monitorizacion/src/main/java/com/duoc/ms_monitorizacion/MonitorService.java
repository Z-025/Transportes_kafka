package com.duoc.ms_monitorizacion;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.kafka.support.KafkaHeaders;
import org.springframework.messaging.handler.annotation.Header;
import org.springframework.stereotype.Service;

@Service
public class MonitorService {

    @Autowired
    private VehiculoRepository repository;

    // Usamos ${...} para que lea el valor real del archivo application.properties
    @KafkaListener(topics = {"ubicaciones_vehiculos", "horarios"}, groupId = "${spring.kafka.consumer.group-id}")
    public void guardarEnOracle(String mensaje, @Header(KafkaHeaders.RECEIVED_TOPIC) String topic) {
        VehiculoEntity entidad = new VehiculoEntity();
        entidad.setTopicoOrigen(topic);
        entidad.setContenido(mensaje);
        entidad.setFechaRegistro(java.time.LocalDateTime.now());
        repository.save(entidad);
    }
}