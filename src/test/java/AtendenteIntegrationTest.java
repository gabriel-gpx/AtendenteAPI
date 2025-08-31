package com.atendeteapi.AtendeAPI;

import com.atendeteapi.AtendeAPI.entity.AtendenteEntity;
import com.atendeteapi.AtendeAPI.repository.AtendenteRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
public class AtendenteIntegrationTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private AtendenteRepository repository;

    @BeforeEach
    void setup() {
        repository.deleteAll(); // limpa o banco antes de cada teste
    }

    @Test
    void testFindAllEmpty() throws Exception {
        mockMvc.perform(get("/atendente"))
                .andExpect(status().isOk())
                .andExpect(content().json("[]"));
    }

    @Test
    void testCreateAndGetById() throws Exception {
        AtendenteEntity atendente = new AtendenteEntity();
        atendente.setNome("Gabriel");
        atendente.setCpf("12345678900");
        atendente.setEmail("gabriel@email.com");
        atendente.setSenha("1234");

        // salva diretamente no repository
        AtendenteEntity saved = repository.save(atendente);

        mockMvc.perform(get("/atendente/" + saved.getId()))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.nome").value("Gabriel"))
                .andExpect(jsonPath("$.cpf").value("12345678900"));
    }

    @Test
    void testUpdate() throws Exception {
        AtendenteEntity atendente = new AtendenteEntity();
        atendente.setNome("Gabriel");
        atendente.setCpf("12345678900");
        atendente.setEmail("gabriel@email.com");
        atendente.setSenha("1234");

        AtendenteEntity saved = repository.save(atendente);

        String jsonUpdate = """
                {
                    "nome": "Gabriel Atualizado",
                    "cpf": "98765432100",
                    "email": "gabriel2@email.com",
                    "senha": "4321"
                }
                """;

        mockMvc.perform(put("/atendente/" + saved.getId())
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(jsonUpdate))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.nome").value("Gabriel Atualizado"))
                .andExpect(jsonPath("$.cpf").value("98765432100"));
    }

    @Test
    void testDelete() throws Exception {
        AtendenteEntity atendente = new AtendenteEntity();
        atendente.setNome("Gabriel");
        atendente.setCpf("12345678900");
        atendente.setEmail("gabriel@email.com");
        atendente.setSenha("1234");

        AtendenteEntity saved = repository.save(atendente);

        mockMvc.perform(delete("/atendente/" + saved.getId()))
                .andExpect(status().isOk());

        // garante que não existe mais
        mockMvc.perform(get("/atendente/" + saved.getId()))
                .andExpect(status().isOk())
                .andExpect(content().string("")); // retornará null
    }
}
