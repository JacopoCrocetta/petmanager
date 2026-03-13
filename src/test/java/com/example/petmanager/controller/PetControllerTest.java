package com.example.petmanager.controller;

import org.junit.jupiter.api.Test;
import org.springframework.test.annotation.DirtiesContext;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import static org.hamcrest.Matchers.hasSize;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.patch;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
@DirtiesContext(classMode = DirtiesContext.ClassMode.AFTER_EACH_TEST_METHOD)
public class PetControllerTest {
    @Autowired
    private MockMvc mockMvc;

    @Test
    void shouldCreatePet() throws Exception {
        String body = """
                {
                  "name": "Milo",
                  "species": "Dog",
                  "age": 4,
                  "ownerName": "Luca"
                }
                """;

        mockMvc.perform(post("/pets")
                .contentType(MediaType.APPLICATION_JSON)
                .content(body))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").exists())
                .andExpect(jsonPath("$.name").value("Milo"))
                .andExpect(jsonPath("$.species").value("Dog"));
    }

    @Test
    void shouldReturn400WhenRequestIsInvalid() throws Exception {
        String body = """
                {
                  "name": "",
                  "species": "",
                  "age": -1
                }
                """;

        mockMvc.perform(post("/pets")
                .contentType(MediaType.APPLICATION_JSON)
                .content(body))
                .andExpect(status().isBadRequest());
    }

    @Test
    void shouldGetAllPets() throws Exception {
        mockMvc.perform(post("/pets")
                .contentType(MediaType.APPLICATION_JSON)
                .content("""
                        {
                          "name": "Milo",
                          "species": "Dog"
                        }
                        """))
                .andExpect(status().isCreated());

        mockMvc.perform(post("/pets")
                .contentType(MediaType.APPLICATION_JSON)
                .content("""
                        {
                          "name": "Luna",
                          "species": "Cat"
                        }
                        """))
                .andExpect(status().isCreated());

        mockMvc.perform(get("/pets"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$", hasSize(2)));
    }

    @Test
    void shouldFilterPetsBySpecies() throws Exception {
        mockMvc.perform(post("/pets")
                .contentType(MediaType.APPLICATION_JSON)
                .content("""
                        {
                          "name": "Milo",
                          "species": "Dog"
                        }
                        """))
                .andExpect(status().isCreated());

        mockMvc.perform(post("/pets")
                .contentType(MediaType.APPLICATION_JSON)
                .content("""
                        {
                          "name": "Luna",
                          "species": "Cat"
                        }
                        """))
                .andExpect(status().isCreated());

        mockMvc.perform(get("/pets").param("species", "Dog"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$", hasSize(1)))
                .andExpect(jsonPath("$[0].species").value("Dog"));
    }

    @Test
    void shouldGetPetById() throws Exception {
        String response = mockMvc.perform(post("/pets")
                .contentType(MediaType.APPLICATION_JSON)
                .content("""
                        {
                          "name": "Milo",
                          "species": "Dog"
                        }
                        """))
                .andExpect(status().isCreated())
                .andReturn()
                .getResponse()
                .getContentAsString();

        long id = extractId(response);

        mockMvc.perform(get("/pets/{id}", id))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(id))
                .andExpect(jsonPath("$.name").value("Milo"));
    }

    @Test
    void shouldUpdatePet() throws Exception {
        String response = mockMvc.perform(post("/pets")
                .contentType(MediaType.APPLICATION_JSON)
                .content("""
                        {
                          "name": "Milo",
                          "species": "Dog"
                        }
                        """))
                .andExpect(status().isCreated())
                .andReturn()
                .getResponse()
                .getContentAsString();

        long id = extractId(response);

        mockMvc.perform(put("/pets/{id}", id)
                .contentType(MediaType.APPLICATION_JSON)
                .content("""
                        {
                          "name": "Milo Updated",
                          "species": "Dog",
                          "age": 5,
                          "ownerName": "Marco"
                        }
                        """))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.name").value("Milo Updated"))
                .andExpect(jsonPath("$.age").value(5))
                .andExpect(jsonPath("$.ownerName").value("Marco"));
    }

    @Test
    void shouldPatchPet() throws Exception {
        String response = mockMvc.perform(post("/pets")
                .contentType(MediaType.APPLICATION_JSON)
                .content("""
                        {
                          "name": "Milo",
                          "species": "Dog",
                          "age": 2
                        }
                        """))
                .andExpect(status().isCreated())
                .andReturn()
                .getResponse()
                .getContentAsString();

        long id = extractId(response);

        mockMvc.perform(patch("/pets/{id}", id)
                .contentType(MediaType.APPLICATION_JSON)
                .content("""
                        {
                          "ownerName": "Giulia"
                        }
                        """))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.name").value("Milo"))
                .andExpect(jsonPath("$.ownerName").value("Giulia"));
    }

    @Test
    void shouldDeletePet() throws Exception {
        String response = mockMvc.perform(post("/pets")
                .contentType(MediaType.APPLICATION_JSON)
                .content("""
                        {
                          "name": "Milo",
                          "species": "Dog"
                        }
                        """))
                .andExpect(status().isCreated())
                .andReturn()
                .getResponse()
                .getContentAsString();

        long id = extractId(response);

        mockMvc.perform(delete("/pets/{id}", id))
                .andExpect(status().isNoContent());

        mockMvc.perform(get("/pets/{id}", id))
                .andExpect(status().isNotFound());
    }

    private long extractId(String json) {
        String idValue = json.replaceAll(".*\"id\":(\\d+).*", "$1");
        return Long.parseLong(idValue);
    }
}
