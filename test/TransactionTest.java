package test;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertEquals;

import java.math.BigDecimal;
import java.time.LocalDate;

import model.Transaction;
import model.TransactionType;
import model.Category;

class TransactionTest {

    @Test
    void shouldRejectZeroAmount() {

        assertThrows(
            IllegalArgumentException.class,
            () -> new Transaction(
                "Carrefour",
                BigDecimal.ZERO,
                LocalDate.of(2026, 11, 24),
                TransactionType.EXPENSE,
                new Category("Food")
            )
        );
    }

    @Test
    void shouldRejectNegativeAmount() {
        assertThrows(
            IllegalArgumentException.class,
            () -> new Transaction(
                "Carrefour",
                new BigDecimal("-50.00"),
                LocalDate.of(2026, 11, 24),
                TransactionType.EXPENSE,
                new Category("Food")
            )
        );
    }

    @Test
    void shouldRejectNullAmount() {
        assertThrows(
            IllegalArgumentException.class,
            () -> new Transaction(
                "Carrefour",
                null,
                LocalDate.of(2026, 11, 24),
                TransactionType.EXPENSE,
                new Category("Food")
            )
        );
    }

    @Test
    void shouldRejectNullDate() {
        assertThrows(
            IllegalArgumentException.class,
            () -> new Transaction(
                "Carrefour",
                new BigDecimal("50.00"),
                null,
                TransactionType.EXPENSE,
                new Category("Food")
            )
        );
    }

    @Test
    void shouldRejectNullType() {
        assertThrows(
            IllegalArgumentException.class,
            () -> new Transaction(
                "Carrefour",
                new BigDecimal("50.00"),
                LocalDate.of(2026, 11, 24),
                null,
                new Category("Food")
            )
        );
    }

    @Test
    void shouldRejectNullDescription() {
        assertThrows(
            IllegalArgumentException.class,
            () -> new Transaction(
                null,
                new BigDecimal("50.00"),
                LocalDate.of(2026, 11, 24),
                TransactionType.EXPENSE,
                new Category("Food")
            )
        );
    }

    @Test
    void shouldRejectEmptyDescription() {
        assertThrows(
            IllegalArgumentException.class,
            () -> new Transaction(
                "",
                new BigDecimal("50.00"),
                LocalDate.of(2026, 11, 24),
                TransactionType.EXPENSE,
                new Category("Food")
            )
        );
    }

    @Test
    void shouldRejectBlankDescription() {
        assertThrows(
            IllegalArgumentException.class,
            () -> new Transaction(
                "   ",
                new BigDecimal("50.00"),
                LocalDate.of(2026, 11, 24),
                TransactionType.EXPENSE,
                new Category("Food")
            )
        );
    }

    @Test
    void shouldAllowCategoryAssignmentAfterCreation() {
        Transaction transaction = new Transaction(
            "Carrefour",
            new BigDecimal("50.00"),
            LocalDate.of(2026, 11, 24),
            TransactionType.EXPENSE,
            null
        );
        Category food = new Category("Food");
        
        transaction.setCategory(food);
        
        assertEquals(food, transaction.getCategory());
    }

    @Test
    void shouldTrimDescription() {
        Transaction transaction = new Transaction(
            "  Carrefour  ",
            new BigDecimal("50.00"),
            LocalDate.of(2026, 11, 24),
            TransactionType.EXPENSE,
            new Category("Food")
        );
        
        assertEquals("Carrefour", transaction.getDescription());
    }
}
    
   
   
    
   
    
   
   
    
   
