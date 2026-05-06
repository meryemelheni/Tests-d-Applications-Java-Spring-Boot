package com.example.testinglab.controller;

import com.example.testinglab.dto.EmployeDTO;
import com.example.testinglab.model.Employe;
import com.example.testinglab.service.EmployeService;
import com.fasterxml.jackson.databind.ObjectMapper;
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
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.csrf;

@WebMvcTest(EmployeController.class)
class EmployeControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private EmployeService service;

    @Autowired
    private ObjectMapper objectMapper;

    @Test
    @WithMockUser
    void listerTous_devrait_retourner_liste_json() throws Exception {
        Employe e1 = new Employe(1L, "Salah", "IT", 3000);
        Employe e2 = new Employe(2L, "Eya", "RH", 2500);
        when(service.listerTous()).thenReturn(Arrays.asList(e1, e2));

        mockMvc.perform(get("/api/employes"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].nom").value("Salah"))
                .andExpect(jsonPath("$[1].nom").value("Eya"));
    }

    @Test
    @WithMockUser
    void trouverParId_introuvable_devrait_retourner_404() throws Exception {
        when(service.trouverParId(99L)).thenReturn(Optional.empty());

        mockMvc.perform(get("/api/employes/99"))
                .andExpect(status().isNotFound());
    }

    @Test
    @WithMockUser
    void creer_corps_invalide_devrait_retourner_400() throws Exception {
        String jsonInvalide = "{\"nom\": \"\", \"salaire\": -500}";

        mockMvc.perform(post("/api/employes")
                        .with(csrf()) // Ajout du jeton CSRF pour Spring Security
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(jsonInvalide))
                .andExpect(status().isBadRequest());

        verify(service, never()).creer(any());
    }
}
