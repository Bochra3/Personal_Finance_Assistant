
package test;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import model.Category;
import model.Transaction;
import model.TransactionType;
import strategy.CategoryAnalysis;

public class CategoryAnalysisTest {

    @Test
    void shouldDetectExpenseAboveCategoryReference() {

        Category food = new Category("Food");

        Transaction transaction = new Transaction(
            "Carrefour",
            new BigDecimal("150.00"),
            LocalDate.of(2026, 11, 24),
            TransactionType.EXPENSE,
            food
        );

        Map<Category, BigDecimal> references = new HashMap<>();
        references.put(food, new BigDecimal("100.00"));

        CategoryAnalysis analysis = new CategoryAnalysis(references);

        List<Transaction> alerts =
            analysis.analyze(Arrays.asList(transaction));

        assertEquals(1, alerts.size());
        assertEquals("Carrefour", alerts.get(0).getDescription());
    }

    @Test
    void shouldIgnoreIncomeAndCategoriesWithoutReference() {
        
        Transaction income = new Transaction(
            "Salary",
            new BigDecimal("1000.00"),
            LocalDate.of(2026, 11, 24),
            TransactionType.INCOME,
            null
        );
        
        Transaction transport = new Transaction(
            "Uber",
            new BigDecimal("150.00"),
            LocalDate.of(2026, 11, 24),
            TransactionType.EXPENSE,
            new Category("Transport")
        );
        
        Map<Category, BigDecimal> references = new HashMap<>();
        references.put(new Category("Food"), new BigDecimal("100.00"));
        
        CategoryAnalysis analysis = new CategoryAnalysis(references);
        
        List<Transaction> alerts = analysis.analyze(Arrays.asList(income, transport));
        
        assertEquals(0, alerts.size());
    }

    @Test
    void shouldHandleEmptyTransactionList() {
        Map<Category, BigDecimal> usualSpending = new HashMap<>();
        usualSpending.put(new Category("Food"), new BigDecimal("100.00"));
        
        CategoryAnalysis analysis = new CategoryAnalysis(usualSpending);
        List<Transaction> alerts = analysis.analyze(new ArrayList<>());
        
        assertTrue(alerts.isEmpty());
    }

    @Test
    void shouldRejectNullReferenceMap() {
        assertThrows(
            IllegalArgumentException.class,
            () -> new CategoryAnalysis(null)
        );
    }

    @Test
    void shouldRejectNullTransactionElement() {
        CategoryAnalysis analysis = new CategoryAnalysis(
            new HashMap<>()
        );
        List<Transaction> transactions = new ArrayList<>();
        transactions.add(null);
        assertThrows(
            IllegalArgumentException.class,
            () -> analysis.analyze(transactions)
        );
    }


}

