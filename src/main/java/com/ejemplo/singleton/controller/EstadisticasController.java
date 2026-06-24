package com.ejemplo.singleton.controller;

import com.ejemplo.singleton.model.EstadisticasResponse;
import com.ejemplo.singleton.service.EstadisticasService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class EstadisticasController {

    private final EstadisticasService estadisticasService;

    public EstadisticasController(EstadisticasService estadisticasService) {
        this.estadisticasService = estadisticasService;
    }

    @GetMapping("/estadisticas")
    public EstadisticasResponse consultarEstadisticas() {
        return estadisticasService.obtenerEstadisticas();
    }
}
