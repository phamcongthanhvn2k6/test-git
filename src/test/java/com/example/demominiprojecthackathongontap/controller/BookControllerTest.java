package com.example.demominiprojecthackathongontap.controller;

import com.example.demominiprojecthackathongontap.exception.BookNotFoundException;
import com.example.demominiprojecthackathongontap.model.Book;
import com.example.demominiprojecthackathongontap.service.BookService;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.util.Arrays;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(BookController.class)
public class BookControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private BookService bookService;

    @Autowired
    private ObjectMapper objectMapper;

    private Book sampleBook;

    @BeforeEach
    void setUp() {
        sampleBook = new Book();
        sampleBook.setId(1L);
        sampleBook.setTitle("Effective Java");
        sampleBook.setAuthor("Joshua Bloch");
        sampleBook.setPublishedYear(2017);
        sampleBook.setQuantity(20);
    }

    // Test case 1: GET /api/books – trả về HTTP 200 và danh sách JSON
    @Test
    void getAllBooks_ReturnsStatus200AndJsonList() throws Exception {
        when(bookService.getAllBooks()).thenReturn(Arrays.asList(sampleBook));

        mockMvc.perform(get("/api/books")
                        .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].title").value("Effective Java"))
                .andExpect(jsonPath("$[0].author").value("Joshua Bloch"));
    }

    // Test case 2: GET /api/books/{id} – trả về HTTP 200 khi tìm thấy
    @Test
    void getBookById_Found_ReturnsStatus200() throws Exception {
        when(bookService.getBookById(1L)).thenReturn(sampleBook);

        mockMvc.perform(get("/api/books/1")
                        .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.title").value("Effective Java"));
    }

    // Test case 3: GET /api/books/{id} – trả về HTTP 404 khi không tìm thấy
    @Test
    void getBookById_NotFound_ReturnsStatus404() throws Exception {
        when(bookService.getBookById(99L)).thenThrow(new BookNotFoundException("Không tìm thấy sách"));

        mockMvc.perform(get("/api/books/99")
                        .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isNotFound());
    }

    // Test case 4: POST /api/books – trả về HTTP 201 sau khi tạo thành công
    @Test
    void addBook_ReturnsStatus201AndCreatedBook() throws Exception {
        when(bookService.addBook(any(Book.class))).thenReturn(sampleBook);

        mockMvc.perform(post("/api/books")
                        .contentType(MediaType.APPLICATION_JSON)
                        // ObjectMapper giúp chuyển đổi Object Java sang chuỗi JSON
                        .content(objectMapper.writeValueAsString(sampleBook)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.title").value("Effective Java"));
    }
}
