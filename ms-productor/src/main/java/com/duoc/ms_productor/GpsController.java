package com.duoc.ms_productor;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.scheduling.annotation.EnableScheduling;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.web.bind.annotation.*;
import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/v1/vehiculos")
@EnableScheduling
public class GpsController {

    @Autowired
    private KafkaTemplate<String, String> kafkaTemplate;
    private Map<String, String> vehiculosMock = new HashMap<>();

    // 1. REQUISITO CRON (Cada 1 segundo)
    @Scheduled(fixedRate = 1000)
    public void cronUbicacion() {
        String data = "{\"patente\":\"BUS-CRON\", \"lat\":-33.45, \"lon\":-70.66, \"time\":\"" + LocalDateTime.now() + "\"}";
        kafkaTemplate.send("ubicaciones_vehiculos", data);
    }

    // 2. REQUISITO CRUD (POSTMAN)
    @PostMapping
    public String crearVehiculo(@RequestBody String datos) {
        kafkaTemplate.send("ubicaciones_vehiculos", datos);
        vehiculosMock.put("NUEVO", datos);
        return "Vehículo creado y enviado a Kafka";
    }

    @GetMapping
    public Map<String, String> obtenerVehiculos() { return vehiculosMock; }

    @PutMapping("/{id}")
    public String actualizarVehiculo(@PathVariable String id, @RequestBody String datos) {
        vehiculosMock.put(id, datos);
        return "Vehículo actualizado";
    }

    @DeleteMapping("/{id}")
    public String eliminarVehiculo(@PathVariable String id) {
        vehiculosMock.remove(id);
        return "Vehículo eliminado";
    }
}