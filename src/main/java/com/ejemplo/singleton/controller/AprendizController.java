package com.ejemplo.singleton.controller;

import com.ejemplo.singleton.service.EstadisticasService;
import java.util.List;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class AprendizController {

    private final EstadisticasService estadisticasService;

    public AprendizController(EstadisticasService estadisticasService) {
        this.estadisticasService = estadisticasService;
    }

    @GetMapping("/aprendices")
    public List<String> consultarAprendices() {
        estadisticasService.registrarConsultaAprendices();
        return List.of("Aprendiz 1", "Aprendiz 2", "Aprendiz 3");
    }
}
