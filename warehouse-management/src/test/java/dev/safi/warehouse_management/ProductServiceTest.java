package dev.safi.warehouse_management;

import dev.safi.warehouse_management.entity.Product;
import dev.safi.warehouse_management.exception.ResourceNotFoundException;
import dev.safi.warehouse_management.repository.ProductRepository;
import dev.safi.warehouse_management.service.ProductService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.lang.module.ResolutionException;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ProductServiceTest {

    @Mock
    private ProductRepository repository;

    @InjectMocks
    private ProductService service;

    @Test
    void saveProduct_shouldReturnSavedProduct() {
        Product product = new Product(null, "Mouse", 50, 25.99);

        when(repository.save(product)).thenReturn(product);

        Product saved = service.saveProduct(product);

        assertNotNull(saved);
        verify(repository, times(1)).save(product);
    }

    @Test
    void getProductById_whenExists_shouldReturnProduct() {
        Product product = new Product(1L, "Keyboard", 30, 45.00);

        when(repository.findById(1L)).thenReturn(Optional.of(product));

        Product result = service.getProductById(1L);

        assertEquals("Keyboard", result.getName());
    }

    @Test
    void getProductById_whenNotExists_shouldThrowException() {
        when(repository.findById(99L)).thenReturn(Optional.empty());

        assertThrows(ResourceNotFoundException.class,
                () -> service.getProductById(99L));
    }
}