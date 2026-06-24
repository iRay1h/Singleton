package com.ejemplo.singleton.controller;

import com.ejemplo.singleton.service.EstadisticasService;
import java.util.List;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class InstructorController {

    private final EstadisticasService estadisticasService;

    public InstructorController(EstadisticasService estadisticasService) {
        this.estadisticasService = estadisticasService;
    }

    @GetMapping("/instructores")
    public List<String> consultarInstructores() {
        estadisticasService.registrarConsultaInstructores();
        return List.of("Instructor 1", "Instructor 2", "Instructor 3");
    }
}
