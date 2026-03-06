package com.duoc.ms_monitorizacion;
import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDateTime;

@Entity
@Data
public class VehiculoEntity {
    @Id @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;
    private String topicoOrigen;
    @Column(length = 1000)
    private String contenido;
    private LocalDateTime fechaRegistro = LocalDateTime.now();
}