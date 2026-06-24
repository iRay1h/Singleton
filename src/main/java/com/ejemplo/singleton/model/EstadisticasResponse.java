package com.ejemplo.singleton.model;

public record EstadisticasResponse(
        int totalConsultasAprendices,
        int totalConsultasInstructores,
        int totalConsultasProgramas,
        int totalConsultas
) {
}
