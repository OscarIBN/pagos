package com.ejercicio2.controller;

import com.ejercicio2.dto.ComidaRequest;
import com.ejercicio2.model.Comida;
import com.ejercicio2.service.ComidaService;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.web.servlet.MockMvc;

import java.util.Arrays;
import java.util.Optional;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(ComidaController.class)
class ComidaControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private ComidaService comidaService;

    @Autowired
    private ObjectMapper objectMapper;

    private Comida comida;
    private ComidaRequest comidaRequest;

    @BeforeEach
    void setUp() {
        comida = new Comida(1L, "Pizza Margherita", "15.99");
        comidaRequest = new ComidaRequest("Pizza Margherita", "15.99");
    }

    @Test
    @WithMockUser(authorities = "SCOPE_read")
    void getAllComidas_ShouldReturnComidas() throws Exception {
        when(comidaService.findAll()).thenReturn(Arrays.asList(comida));

        mockMvc.perform(get("/api/v1/comidas"))
                .andExpect(status().isOk())
                .andExpect(content().contentType(MediaType.APPLICATION_JSON))
                .andExpect(jsonPath("$[0].id").value(1))
                .andExpect(jsonPath("$[0].nombre").value("Pizza Margherita"))
                .andExpect(jsonPath("$[0].precio").value("15.99"));

        verify(comidaService).findAll();
    }

    @Test
    @WithMockUser(authorities = "SCOPE_read")
    void getComidaById_WhenExists_ShouldReturnComida() throws Exception {
        when(comidaService.findById(1L)).thenReturn(Optional.of(comida));

        mockMvc.perform(get("/api/v1/comidas/1"))
                .andExpect(status().isOk())
                .andExpect(content().contentType(MediaType.APPLICATION_JSON))
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.nombre").value("Pizza Margherita"))
                .andExpect(jsonPath("$.precio").value("15.99"));

        verify(comidaService).findById(1L);
    }

    @Test
    @WithMockUser(authorities = "SCOPE_read")
    void getComidaById_WhenNotExists_ShouldReturnNotFound() throws Exception {
        when(comidaService.findById(999L)).thenReturn(Optional.empty());

        mockMvc.perform(get("/api/v1/comidas/999"))
                .andExpect(status().isNotFound());

        verify(comidaService).findById(999L);
    }

    @Test
    @WithMockUser(authorities = "SCOPE_write")
    void createComida_WithValidData_ShouldReturnCreated() throws Exception {
        when(comidaService.save(any(ComidaRequest.class))).thenReturn(comida);

        mockMvc.perform(post("/api/v1/comidas")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(comidaRequest)))
                .andExpect(status().isCreated())
                .andExpect(content().contentType(MediaType.APPLICATION_JSON))
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.nombre").value("Pizza Margherita"))
                .andExpect(jsonPath("$.precio").value("15.99"));

        verify(comidaService).save(any(ComidaRequest.class));
    }

    @Test
    @WithMockUser(authorities = "SCOPE_write")
    void createComida_WithInvalidData_ShouldReturnBadRequest() throws Exception {
        ComidaRequest invalidRequest = new ComidaRequest("", "");

        mockMvc.perform(post("/api/v1/comidas")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(invalidRequest)))
                .andExpect(status().isBadRequest());

        verify(comidaService, never()).save(any(ComidaRequest.class));
    }

    @Test
    @WithMockUser(authorities = "SCOPE_write")
    void updateComida_WhenExists_ShouldReturnUpdated() throws Exception {
        Comida updatedComida = new Comida(1L, "Pizza Pepperoni", "18.99");
        when(comidaService.update(eq(1L), any(ComidaRequest.class)))
                .thenReturn(Optional.of(updatedComida));

        mockMvc.perform(put("/api/v1/comidas/1")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(comidaRequest)))
                .andExpect(status().isOk())
                .andExpect(content().contentType(MediaType.APPLICATION_JSON))
                .andExpect(jsonPath("$.nombre").value("Pizza Pepperoni"))
                .andExpect(jsonPath("$.precio").value("18.99"));

        verify(comidaService).update(eq(1L), any(ComidaRequest.class));
    }

    @Test
    @WithMockUser(authorities = "SCOPE_write")
    void updateComida_WhenNotExists_ShouldReturnNotFound() throws Exception {
        when(comidaService.update(eq(999L), any(ComidaRequest.class)))
                .thenReturn(Optional.empty());

        mockMvc.perform(put("/api/v1/comidas/999")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(comidaRequest)))
                .andExpect(status().isNotFound());

        verify(comidaService).update(eq(999L), any(ComidaRequest.class));
    }

    @Test
    @WithMockUser(authorities = "SCOPE_write")
    void deleteComida_WhenExists_ShouldReturnNoContent() throws Exception {
        when(comidaService.deleteById(1L)).thenReturn(true);

        mockMvc.perform(delete("/api/v1/comidas/1"))
                .andExpect(status().isNoContent());

        verify(comidaService).deleteById(1L);
    }

    @Test
    @WithMockUser(authorities = "SCOPE_write")
    void deleteComida_WhenNotExists_ShouldReturnNotFound() throws Exception {
        when(comidaService.deleteById(999L)).thenReturn(false);

        mockMvc.perform(delete("/api/v1/comidas/999"))
                .andExpect(status().isNotFound());

        verify(comidaService).deleteById(999L);
    }

    @Test
    @WithMockUser(authorities = "SCOPE_read")
    void accessWriteEndpoint_WithReadScope_ShouldReturnForbidden() throws Exception {
        mockMvc.perform(post("/api/v1/comidas")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(comidaRequest)))
                .andExpect(status().isForbidden());

        verify(comidaService, never()).save(any(ComidaRequest.class));
    }
}

