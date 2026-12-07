package uk.ac.westminster.products_api;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.util.Optional;
import uk.ac.westminster.products_api.repository.InMemoryProductRepository;

import static org.junit.jupiter.api.Assertions.*;

class InMemoryProductRepositoryTest {

    private InMemoryProductRepository repository;

    @BeforeEach
    void setUp() {
        repository = new InMemoryProductRepository();
    }

    @Test
    void shouldAssignIdWhenSavingNewProduct() {

        // Arrange
        Product notes = new DigitalProduct(
                null, "Course notes", 4.99, "/dl/2", 1.1
        );

        // Act
        Product saved = repository.save(notes);

        // Assert
        assertNotNull(saved.getId());
        assertSame(notes, repository.findById(saved.getId()).get());
    }

    @Test
    void shouldReturnEmptyWhenIdDoesNotExist() {

        // Arrange
        Long nonExistingId = 999L;

        // Act
        Optional<Product> result = repository.findById(nonExistingId);

        // Assert
        assertTrue(result.isEmpty());
    }

    @Test
    void shouldDeleteProduct() {

        // Arrange
        Product notes = new DigitalProduct(
                null, "Course notes", 4.99, "/dl/2", 1.1
        );

        Product saved = repository.save(notes);
        Long savedId = saved.getId();

        // Act
        repository.delete(savedId);

        // Assert
        assertTrue(repository.findById(savedId).isEmpty());
    }
}