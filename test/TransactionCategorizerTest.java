package test;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.math.BigDecimal;
import java.time.LocalDate;

import model.Category;
import model.Transaction;
import model.TransactionType;
import strategy.KeywordCategorization;
import strategy.ManualCategorization;
import service.TransactionCategorizer;

public class TransactionCategorizerTest {

    @Test
    void shouldCategorizeAndAssignCategoryToTransaction() {

        Transaction transaction = new Transaction(
            "Carrefour",
            new BigDecimal("50.00"),
            LocalDate.of(2026, 11, 24),
            TransactionType.EXPENSE,
            null
        );

        TransactionCategorizer categorizer =
            new TransactionCategorizer(new KeywordCategorization());

        categorizer.categorizeAndAssign(transaction);

        assertEquals(
            new Category("Food"),
            transaction.getCategory()
        );
    }


    @Test
    void shouldAllowChangingCategorizationStrategy() {
        Transaction transaction = new Transaction(
        
            "Netflix subscription",
            new BigDecimal("20.00"),
            LocalDate.of(2026, 11, 24),
            TransactionType.EXPENSE,
            null
        );
        
        TransactionCategorizer categorizer = new TransactionCategorizer(new KeywordCategorization());
        categorizer.categorizeAndAssign(transaction);
        
        assertEquals(
            new Category("Entertainment"),
            transaction.getCategory()
        );
        categorizer.setStrategy(
            new ManualCategorization(new Category("Food"))
        );
        
        transaction = new Transaction(
            "Netflix subscription",
            new BigDecimal("20.00"),
            LocalDate.of(2026, 11, 24),
            TransactionType.EXPENSE,
            null
        );
        
        categorizer.categorizeAndAssign(transaction);
        
        assertEquals(
            new Category("Food"),
            transaction.getCategory()
        );
    }

    @Test
    void shouldRejectNullCategoryReturnedByStrategy() {
        Transaction transaction = new Transaction(
            "Carrefour",
            new BigDecimal("50.00"),
            LocalDate.of(2026, 11, 24),
            TransactionType.EXPENSE,
            null
        );
        TransactionCategorizer categorizer = new TransactionCategorizer(t -> null);
        
        assertThrows(
            IllegalStateException.class,
            () -> categorizer.categorizeAndAssign(transaction)
        );
    }

    @Test
    void shouldRejectNullTransaction() {
        
        TransactionCategorizer categorizer = new TransactionCategorizer(new KeywordCategorization());
        
        assertThrows(
            IllegalArgumentException.class,
            () -> categorizer.categorizeAndAssign(null)
        );
    }

}
