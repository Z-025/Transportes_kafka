package com.duoc.ms_procesador;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
public class ProcesadorService {

    @Autowired
    private KafkaTemplate<String, String> kafkaTemplate;

    @KafkaListener(topics = "ubicaciones_vehiculos", groupId = "grupo-procesador")
    public void procesarUbicacion(String mensaje) {
        System.out.println("Procesando GPS: " + mensaje);
        String nuevoHorario = "{\"estado\":\"En tiempo\", \"llegada_estimada\":\"15:30\", \"origen_gps\":\"" + mensaje + "\"}";
        kafkaTemplate.send("horarios", nuevoHorario);
    }
}