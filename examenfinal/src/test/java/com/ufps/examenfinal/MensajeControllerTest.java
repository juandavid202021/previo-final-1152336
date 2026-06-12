package com.ufps.examenfinal;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.ufps.examenfinal.mensajes.MensajeController;
import com.ufps.examenfinal.mensajes.MensajeService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.web.servlet.MockMvc;

import java.util.List;

import static org.hamcrest.Matchers.anyOf;
import static org.hamcrest.Matchers.is;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(MensajeController.class)
public class MensajeControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @MockBean
    private MensajeService mensajeService;

    // Prueba 1 – bandeja-entrada con usuario autenticado → 200 OK
    @Test
    @WithMockUser(username = "usuario1")
    void getBandejaEntrada_autenticado_retorna200() throws Exception {
        when(mensajeService.getBandejaEntrada(anyString())).thenReturn(List.of());

        mockMvc.perform(get("/api/mensajes/bandeja-entrada"))
                .andExpect(status().isOk());
    }

    // Prueba 2 – bandeja-entrada sin autenticación → 401 o 403
    @Test
    void getBandejaEntrada_sinAutenticacion_retorna401o403() throws Exception {
        mockMvc.perform(get("/api/mensajes/bandeja-entrada"))
                .andExpect(status().is(anyOf(is(401), is(403))));
    }

    // Prueba 3 – POST con cuerpo vacío → 400 Bad Request
    @Test
    @WithMockUser(username = "usuario1")
    void enviarMensaje_camposVacios_retorna400() throws Exception {
        mockMvc.perform(post("/api/mensajes")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{}"))
                .andExpect(status().isBadRequest());
    }
}
