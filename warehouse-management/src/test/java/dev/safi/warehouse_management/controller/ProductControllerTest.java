package dev.safi.warehouse_management.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import dev.safi.warehouse_management.service.ProductService;
import dev.safi.warehouse_management.entity.Product;
import dev.safi.warehouse_management.exception.ResourceNotFoundException;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(ProductController.class)
class ProductControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private ProductService service;

    @Autowired
    private ObjectMapper objectMapper;

    @Test
    void addProduct_shouldReturnCreated() throws Exception {
        Product product = new Product(1L, "Mouse", 50, 25.99);

        when(service.saveProduct(any(Product.class))).thenReturn(product);

        mockMvc.perform(post("/products")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(product)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.name").value("Mouse"));
    }

    @Test
    void getProduct_whenExists_shouldReturnOk() throws Exception {
        Product product = new Product(1L, "Keyboard", 30, 45.00);

        when(service.getProductById(1L)).thenReturn(product);

        mockMvc.perform(get("/products/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.name").value("Keyboard"));
    }

    @Test
    void getProduct_whenNotExists_shouldReturnNotFound() throws Exception {
        when(service.getProductById(99L))
                .thenThrow(new ResourceNotFoundException("Not Found"));

        mockMvc.perform(get("/products/99"))
                .andExpect(status().isNotFound());
    }
}