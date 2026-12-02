package com.example.mvctesting.controller;

import com.example.mvctesting.model.Book;
import com.example.mvctesting.repository.BookRepository;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.MvcResult;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
class BookControllerMvcTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @Autowired
    private BookRepository bookRepository;

    @BeforeEach
    void clearBooks() {
        bookRepository.deleteAll();
    }

    @Test
    void shouldCreateReadUpdateAndDeleteBookThroughMvc() throws Exception {
        MvcResult createResult = mockMvc.perform(post("/api/books")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {
                                  "title": "Dune",
                                  "author": "Frank Herbert",
                                  "isbn": "9780441013593"
                                }
                                """))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").isNumber())
                .andExpect(jsonPath("$.title").value("Dune"))
                .andReturn();

        Book created = objectMapper.readValue(
                createResult.getResponse().getContentAsString(), Book.class);
        String bookUrl = "/api/books/" + created.getId();

        mockMvc.perform(get(bookUrl))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.author").value("Frank Herbert"));

        mockMvc.perform(put(bookUrl)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {
                                  "title": "Dune Messiah",
                                  "author": "Frank Herbert",
                                  "isbn": "9780593098233"
                                }
                                """))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.title").value("Dune Messiah"));

        mockMvc.perform(delete(bookUrl))
                .andExpect(status().isNoContent());

        mockMvc.perform(get(bookUrl))
                .andExpect(status().isNotFound());
    }

    @Test
    void shouldReturnNotFoundForUnknownBook() throws Exception {
        mockMvc.perform(get("/api/books/999999"))
                .andExpect(status().isNotFound());
    }

    @Test
    void shouldRejectBookWithoutRequiredFields() throws Exception {
        mockMvc.perform(post("/api/books")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {
                                  "title": " ",
                                  "author": "",
                                  "isbn": ""
                                }
                                """))
                .andExpect(status().isBadRequest());
    }
}