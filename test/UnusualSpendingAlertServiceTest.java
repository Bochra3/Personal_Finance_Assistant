package test;
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.time.LocalDate;

import model.*;
import service.*;
import strategy.ThresholdAnalysis;

public class UnusualSpendingAlertServiceTest {

    @Test
    public void shouldCreateAlertForUnusualTransaction() {

        // Arrange: create an account.
        Account account = new Account(
            "Bochra",
            new BigDecimal("1000")
        );

        // Create an expense of 500.
        Category food = new Category("Food");

        Transaction expense = new Transaction(
            "Expensive restaurant",
            new BigDecimal("500"),
            LocalDate.now(),
            TransactionType.EXPENSE,
            food
        );

        account.addTransaction(expense);

        // Configure the analyzer with a threshold of 200.
        SpendingAnalyzer analyzer = new SpendingAnalyzer(
            new ThresholdAnalysis(new BigDecimal("200"))
        );

        UnusualSpendingAlertService alertService =
            new UnusualSpendingAlertService(analyzer);

        // Act: check the account's transactions.
        alertService.checkUnusualTransactions(account);

        // Assert: verify that an alert was created.
        assertEquals(1, account.getAlerts().size());

        Alert alert = account.getAlerts().get(0);

        assertEquals(AlertType.UNUSUAL_TRANSACTION, alert.getType());
        assertSame(expense, alert.getRelatedTransaction());
        assertEquals(ReviewStatus.PENDING, alert.getReviewStatus());
    }

    @Test
    public void shouldNotCreateDuplicateAlertsForSameTransaction() {
        Account account = new Account(
            "Sarah",
            new BigDecimal("1000")
        );
        
        Transaction expense = new Transaction(
            "Expensive restaurant",
            new BigDecimal("500"),
            LocalDate.now(),
            TransactionType.EXPENSE,
            new Category("Food")
        );
        account.addTransaction(expense);

        SpendingAnalyzer analyzer = new SpendingAnalyzer(
            new ThresholdAnalysis(new BigDecimal("200"))
        );
        UnusualSpendingAlertService alertService =
        new UnusualSpendingAlertService(analyzer);
        
        // Check the same account twice.
        alertService.checkUnusualTransactions(account);
        alertService.checkUnusualTransactions(account);
        
        // There should still be only one alert.
        assertEquals(1, account.getAlerts().size());
        }
}

