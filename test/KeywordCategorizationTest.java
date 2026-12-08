package test;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

import java.math.BigDecimal;
import java.time.LocalDate;

import model.Category;
import model.Transaction;
import model.TransactionType;
import strategy.KeywordCategorization;

public class KeywordCategorizationTest {

    @Test
    void shouldCategorizeCarrefourAsFood() {

        Transaction transaction = new Transaction(
            "Carrefour",
            new BigDecimal("50.00"),
            LocalDate.of(2026, 11, 24),
            TransactionType.EXPENSE,
            null
        );

        KeywordCategorization strategy =
            new KeywordCategorization();

        Category result = strategy.categorize(transaction);

        assertEquals(
            new Category("Food"),
            result
        );
    }


    @Test
    void shouldCategorizeUberAsTransport() {
        Transaction transaction = new Transaction(
            "Uber",
            new BigDecimal("15.00"),
            LocalDate.of(2026, 11, 24),
            TransactionType.EXPENSE,
            null
        );
        KeywordCategorization strategy = new KeywordCategorization();
        
        Category result = strategy.categorize(transaction);
        
        assertEquals(
            new Category("Transport"),
            result
        );
    }

    @Test
    void shouldCategorizeNetflixAsEntertainment() {
        
        Transaction transaction = new Transaction(
            "Netflix subscription",
            new BigDecimal("20.00"),
            LocalDate.of(2026, 11, 24),
            TransactionType.EXPENSE,
            null
        );
        
        KeywordCategorization strategy = new KeywordCategorization();
        Category result = strategy.categorize(transaction);
        
        assertEquals( 
            new Category("Entertainment"),
            result
        );
    }

    @Test
    void shouldCategorizeUnknownDescriptionAsOther() {
        
        Transaction transaction = new Transaction(
            "Unknown shop",
            new BigDecimal("25.00"),
            LocalDate.of(2026, 11, 24),
            TransactionType.EXPENSE,
            null
        );
        
        KeywordCategorization strategy = new KeywordCategorization();
        
        Category result = strategy.categorize(transaction);
        
        assertEquals(
            new Category("Other"),
            result
        );
    }
}
