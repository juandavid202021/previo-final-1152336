package com.ufps.examenfinal;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.web.servlet.MockMvc;

import java.util.Map;

import static org.hamcrest.Matchers.anyOf;
import static org.hamcrest.Matchers.is;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
public class SolicitudSecurityTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    // Prueba 1 – POST sin autenticación → 401 o 403
    @Test
    void crearSolicitud_sinAutenticacion_retorna401o403() throws Exception {
        String body = objectMapper.writeValueAsString(
                Map.of("tipo", "SOPORTE", "descripcion", "Necesito soporte")
        );
        mockMvc.perform(post("/api/solicitudes")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(body))
                .andExpect(status().is(anyOf(is(401), is(403))));
    }

    // Prueba 2 – POST con usuario autenticado (rol USER) → 201 Created
    @Test
    @WithMockUser(username = "usuario1", roles = {"USER"})
    void crearSolicitud_usuarioAutenticado_retorna201() throws Exception {
        String body = objectMapper.writeValueAsString(
                Map.of("tipo", "SOPORTE", "descripcion", "Necesito soporte técnico")
        );
        mockMvc.perform(post("/api/solicitudes")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(body))
                .andExpect(status().isCreated());
    }

    // Prueba 3 – PUT aprobar con rol USER (sin ADMIN) → 403 Forbidden
    @Test
    @WithMockUser(username = "usuario1", roles = {"USER"})
    void aprobarSolicitud_rolUser_retorna403() throws Exception {
        mockMvc.perform(put("/api/solicitudes/9999/aprobar")
                        .param("observacion", "Test"))
                .andExpect(status().isForbidden());
    }
}
