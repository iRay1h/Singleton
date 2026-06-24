package com.ejemplo.singleton.controller;

import com.ejemplo.singleton.service.EstadisticasService;
import java.util.List;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class ProgramaController {

    private final EstadisticasService estadisticasService;

    public ProgramaController(EstadisticasService estadisticasService) {
        this.estadisticasService = estadisticasService;
    }

    @GetMapping("/programas")
    public List<String> consultarProgramas() {
        estadisticasService.registrarConsultaProgramas();
        return List.of("Analisis y Desarrollo de Software", "Gestion Administrativa", "Contabilidad");
    }
}
