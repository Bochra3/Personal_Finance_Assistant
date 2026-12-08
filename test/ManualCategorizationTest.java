package test;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

import java.math.BigDecimal;
import java.time.LocalDate;

import model.Category;
import model.Transaction;
import model.TransactionType;
import strategy.ManualCategorization;

public class ManualCategorizationTest {

    @Test
    void shouldReturnSelectedCategory() {

        Category selectedCategory = new Category("Shopping");

        Transaction transaction = new Transaction(
            "New clothes",
            new BigDecimal("80.00"),
            LocalDate.of(2026, 11, 24),
            TransactionType.EXPENSE,
            null
        );

        ManualCategorization strategy =
            new ManualCategorization(selectedCategory);

        Category result = strategy.categorize(transaction);

        assertEquals(selectedCategory, result);
    }


    @Test
    void shouldIgnoreTransactionDescription() {
        Category selectedCategory = new Category("Food");
        
        Transaction transaction = new Transaction(
            "Netflix subscription",
            new BigDecimal("20.00"),
            LocalDate.of(2026, 11, 24),
            TransactionType.EXPENSE,
            null
        );
        
        ManualCategorization strategy = new ManualCategorization(selectedCategory);

        Category result = strategy.categorize(transaction);
        
        assertEquals(new Category("Food"), result);
    }
}
