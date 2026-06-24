package com.ejemplo.singleton.controller;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.web.servlet.MockMvc;

@SpringBootTest
@AutoConfigureMockMvc
class EstadisticasControllerTests {

    @Autowired
    private MockMvc mockMvc;

    @Test
    void acumulaLasConsultasDeTodosLosControladores() throws Exception {
        mockMvc.perform(get("/aprendices")).andExpect(status().isOk());
        mockMvc.perform(get("/aprendices")).andExpect(status().isOk());
        mockMvc.perform(get("/instructores")).andExpect(status().isOk());
        mockMvc.perform(get("/programas")).andExpect(status().isOk());
        mockMvc.perform(get("/programas")).andExpect(status().isOk());

        mockMvc.perform(get("/estadisticas"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.totalConsultasAprendices").value(2))
                .andExpect(jsonPath("$.totalConsultasInstructores").value(1))
                .andExpect(jsonPath("$.totalConsultasProgramas").value(2))
                .andExpect(jsonPath("$.totalConsultas").value(5));
    }
}
