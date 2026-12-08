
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
import strategy.SpendingAnalysisStrategy;
import strategy.ThresholdAnalysis;
import service.SpendingAnalyzer;

public class SpendingAnalyzerTest {

    @Test
    void shouldUseSelectedStrategyToAnalyzeTransactions() {

        Transaction expense1 = new Transaction(
            "Carrefour",
            new BigDecimal("150.00"),
            LocalDate.of(2026, 11, 24),
            TransactionType.EXPENSE,
            new Category("Food")
        );

        Transaction expense2 = new Transaction(
            "Uber",
            new BigDecimal("50.00"),
            LocalDate.of(2026, 11, 24),
            TransactionType.EXPENSE,
            new Category("Transport")
        );

        List<Transaction> transactions =
            Arrays.asList(expense1, expense2);

        SpendingAnalyzer analyzer =
            new SpendingAnalyzer(
                new ThresholdAnalysis(new BigDecimal("100.00"))
            );

        List<Transaction> alerts =
            analyzer.analyzeTransactions(transactions);

        assertEquals(1, alerts.size());
        assertEquals("Carrefour", alerts.get(0).getDescription());
    }

    @Test
    void shouldRejectNullStrategy() {
        assertThrows(
            IllegalArgumentException.class,
            () -> new SpendingAnalyzer(null)
        );
    }

    @Test
    void shouldHandleEmptyTransactionList() {
        SpendingAnalysisStrategy strategy = new ThresholdAnalysis(
            new BigDecimal("100")
        );
        SpendingAnalyzer analyzer = new SpendingAnalyzer(strategy);
        List<Transaction> transactions = new ArrayList<>();
        List<Transaction> result = analyzer.analyzeTransactions(transactions);
        assertTrue(result.isEmpty());
    }

}
