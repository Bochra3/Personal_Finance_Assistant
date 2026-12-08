
package test;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import model.Category;
import model.Transaction;
import model.TransactionType;
import strategy.ThresholdAnalysis;

public class ThresholdAnalysisTest {

    @Test
    void shouldDetectExpensesAboveThreshold() {

        Transaction expense1 = new Transaction(
            "Carrefour",
            new BigDecimal("150.00"),
            LocalDate.of(2026, 11, 24),
            TransactionType.EXPENSE,
            new Category("Food")
        );

        Transaction expense2 = new Transaction(
            "Uber",
            new BigDecimal("80.00"),
            LocalDate.of(2026, 11, 24),
            TransactionType.EXPENSE,
            new Category("Transport")
        );

        Transaction income = new Transaction(
            "Salary",
            new BigDecimal("500.00"),
            LocalDate.of(2026, 11, 24),
            TransactionType.INCOME,
            null
        );

        List<Transaction> transactions =
            Arrays.asList(expense1, expense2, income);

        ThresholdAnalysis analysis =
            new ThresholdAnalysis(new BigDecimal("100.00"));

        List<Transaction> alerts = analysis.analyze(transactions);

        assertEquals(1, alerts.size());
        assertEquals("Carrefour", alerts.get(0).getDescription());
    }

    @Test
    void shouldNotDetectExpenseEqualToThreshold() {
        
        Transaction transaction = new Transaction(
            "Carrefour",
            new BigDecimal("100.00"),
            LocalDate.of(2026, 11, 24),
            TransactionType.EXPENSE,
            new Category("Food")
        );
        
        ThresholdAnalysis analysis = new ThresholdAnalysis(new BigDecimal("100.00"));
        
        List<Transaction> alerts = analysis.analyze(Arrays.asList(transaction));
        
        assertEquals(0, alerts.size());
    }

    @Test
    void shouldHandleEmptyTransactionList() {
        ThresholdAnalysis analysis =
        new ThresholdAnalysis(new BigDecimal("100.00"));
        List<Transaction> alerts = analysis.analyze(new ArrayList<>());
        assertTrue(alerts.isEmpty());
    }

    @Test
    void shouldRejectNegativeThreshold() {
        assertThrows(
            IllegalArgumentException.class,
            () -> new ThresholdAnalysis(new BigDecimal("-50.00"))
        );
    }

    @Test
    void shouldRejectNullTransactionList() {
        ThresholdAnalysis analysis = new ThresholdAnalysis(
        new BigDecimal("100")
    );
        assertThrows(
            IllegalArgumentException.class,
            () -> analysis.analyze(null)
        );
    }
}



