package com.ejemplo.singleton.service;

import com.ejemplo.singleton.model.EstadisticasResponse;
import java.util.concurrent.atomic.AtomicInteger;
import org.springframework.stereotype.Service;

@Service
public class EstadisticasService {

    private final AtomicInteger consultasAprendices = new AtomicInteger();
    private final AtomicInteger consultasInstructores = new AtomicInteger();
    private final AtomicInteger consultasProgramas = new AtomicInteger();

    public void registrarConsultaAprendices() {
        consultasAprendices.incrementAndGet();
    }

    public void registrarConsultaInstructores() {
        consultasInstructores.incrementAndGet();
    }

    public void registrarConsultaProgramas() {
        consultasProgramas.incrementAndGet();
    }

    public EstadisticasResponse obtenerEstadisticas() {
        int aprendices = consultasAprendices.get();
        int instructores = consultasInstructores.get();
        int programas = consultasProgramas.get();

        return new EstadisticasResponse(
                aprendices,
                instructores,
                programas,
                aprendices + instructores + programas
        );
    }
}
