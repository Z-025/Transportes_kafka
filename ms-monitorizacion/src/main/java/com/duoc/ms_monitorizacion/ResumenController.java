package com.duoc.ms_monitorizacion;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/v1/resumen-diario")
public class ResumenController {
    @Autowired
    private VehiculoRepository repository;

    @GetMapping
    public List<Object[]> obtenerResumen() { return repository.obtenerResumenDiario(); }
}