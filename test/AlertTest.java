
package test;

import org.junit.jupiter.api.Test;

import static org.junit.Assert.assertNull;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.math.BigDecimal;
import java.time.LocalDate;

import model.Alert;
import model.AlertType;
import model.Category;
import model.ReviewStatus;
import model.Transaction;
import model.TransactionType;

public class AlertTest {

    @Test
    void shouldCreateUnusualTransactionAlertWithPendingStatus() {

        Transaction transaction = new Transaction(
            "Expensive purchase",
            new BigDecimal("500.00"),
            LocalDate.of(2026, 11, 26),
            TransactionType.EXPENSE,
            new Category("Other")
        );

        Alert alert = new Alert(
            "Unusual transaction detected",
            AlertType.UNUSUAL_TRANSACTION,
            transaction
        );

        assertEquals(transaction, alert.getRelatedTransaction());
        assertEquals(ReviewStatus.PENDING, alert.getReviewStatus());
    }

    @Test
    void shouldCreateBudgetAlertWithoutReviewStatus() {
        
        Alert alert = new Alert(
            "Food budget exceeded",
            AlertType.BUDGET_EXCEEDED
        );

        assertNull(alert.getRelatedTransaction());
        assertNull(alert.getReviewStatus());
    }

    @Test
    void shouldUpdateReviewStatusBasedOnUserDecision() {
        
        Transaction transaction = new Transaction(
            "Expensive purchase",
            new BigDecimal("500.00"),
            LocalDate.of(2026, 11, 26),
            TransactionType.EXPENSE,
            new Category("Other")
        );
        
        Alert alert = new Alert(
            "Unusual transaction detected",
            AlertType.UNUSUAL_TRANSACTION,
            transaction
        );
        
        alert.confirmTransaction();
        assertEquals(ReviewStatus.CONFIRMED, alert.getReviewStatus());
        
        alert.markAsUnrecognized();
        assertEquals(ReviewStatus.UNRECOGNIZED, alert.getReviewStatus());
        
        alert.markAsNotSure();
        assertEquals(ReviewStatus.NOT_SURE, alert.getReviewStatus());
    }

    @Test
    void shouldNotAllowReviewingBudgetAlert() {
        
        Alert alert = new Alert(
            "Food budget exceeded",
            AlertType.BUDGET_EXCEEDED
        );
        
        assertThrows(
            IllegalStateException.class,
            () -> alert.confirmTransaction()
        );
    }
}
