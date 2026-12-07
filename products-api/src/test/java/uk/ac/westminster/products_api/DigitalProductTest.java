package uk.ac.westminster.products_api;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class DigitalProductTest {

    @Test
    void shouldUpdatePriceWhenValid() {

        // Arrange
        DigitalProduct ebook = new DigitalProduct(
                1L, "E-book", 9.99, "/dl/1", 4.2
        );

        // Act
        ebook.setPrice(7.49);

        // Assert
        assertEquals(7.49, ebook.getPrice(), 0.001);
    }

    @Test
    void shouldRejectNegativePrice() {

        // Arrange
        DigitalProduct ebook = new DigitalProduct(
                1L, "E-book", 9.99, "/dl/1", 4.2
        );

        // Act & Assert
        assertThrows(IllegalArgumentException.class,
                () -> ebook.setPrice(-0.01));
    }

    @Test
    void shouldApplyOrdinaryDiscount() {
        DigitalProduct ebook = new DigitalProduct(
                1L, "E-book", 9.99, "/dl/1", 4.2
        );

        ebook.applyDiscount(0.10);

        assertEquals(8.991, ebook.getDiscountedPrice(), 0.001);
    }

    @Test
    void shouldAcceptZeroDiscount() {
        DigitalProduct ebook = new DigitalProduct(
                1L, "E-book", 9.99, "/dl/1", 4.2
        );

        ebook.applyDiscount(0.0);

        assertEquals(9.99, ebook.getDiscountedPrice(), 0.001);
    }

    @Test
    void shouldAcceptMaximumDiscount() {
        DigitalProduct ebook = new DigitalProduct(
                1L, "E-book", 9.99, "/dl/1", 4.2
        );

        ebook.applyDiscount(0.20);

        assertEquals(7.992, ebook.getDiscountedPrice(), 0.001);
    }

    @Test
    void shouldRejectNegativeDiscount() {
        DigitalProduct ebook = new DigitalProduct(
                1L, "E-book", 9.99, "/dl/1", 4.2
        );

        assertThrows(IllegalArgumentException.class,
                () -> ebook.applyDiscount(-0.01));
    }

    @Test
    void shouldRejectDiscountAboveTwentyPercent() {
        DigitalProduct ebook = new DigitalProduct(
                1L, "E-book", 9.99, "/dl/1", 4.2
        );

        assertThrows(IllegalArgumentException.class,
                () -> ebook.applyDiscount(0.21));
    }

    @Test
    void shouldKeepOriginalPriceWhenDiscountIsRejected() {
        // Arrange
        DigitalProduct ebook = new DigitalProduct(
                1L, "E-book", 9.99, "/dl/1", 4.2
        );

        ebook.applyDiscount(0.0);

        // Act & Assert
        assertThrows(IllegalArgumentException.class,
                () -> ebook.applyDiscount(0.21));

        // Assert
        assertEquals(9.99, ebook.getDiscountedPrice(), 0.001);
    }
}