package test;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.YearMonth;
import java.util.ArrayList;
import java.util.List;

import model.Budget;
import model.Category;
import model.Transaction;
import model.TransactionType;

public class BudgetTest {

    @Test
    void shouldCalculateSpentForCategoryAndPeriod() {

        Category food = new Category("Food");

        Transaction t1 = new Transaction(
            "Groceries",
            new BigDecimal("50.00"),
            LocalDate.of(2026, 11, 10),
            TransactionType.EXPENSE,
            food
        );

        Transaction t2 = new Transaction(
            "Restaurant",
            new BigDecimal("30.00"),
            LocalDate.of(2026, 11, 15),
            TransactionType.EXPENSE,
            food
        );

        Transaction t3 = new Transaction(
            "Uber",
            new BigDecimal("20.00"),
            LocalDate.of(2026, 11, 18),
            TransactionType.EXPENSE,
            new Category("Transport")
        );

        Transaction t4 = new Transaction(
            "Salary",
            new BigDecimal("1000.00"),
            LocalDate.of(2026, 11, 20),
            TransactionType.INCOME,
            new Category("Salary")
        );

        List<Transaction> transactions =
            List.of(t1, t2, t3, t4);

        Budget budget = new Budget(
            new BigDecimal("200.00"),
            YearMonth.of(2026, 11),
            food
        );

        assertEquals(
            new BigDecimal("80.00"),
            budget.calculateSpent(transactions)
        );
    }


    @Test
    void shouldCalculateRemainingBudget() {

        Category food = new Category("Food");

    
        Transaction t1 = new Transaction(
            "Groceries",
            new BigDecimal("50.00"),
            LocalDate.of(2026, 11, 10),
            TransactionType.EXPENSE,
            food
        );
        
        Transaction t2 = new Transaction(
            "Restaurant",
            new BigDecimal("30.00"),
            LocalDate.of(2026, 11, 15),
            TransactionType.EXPENSE,
            food
        );
        
        List<Transaction> transactions = List.of(t1, t2);
        
        Budget budget = new Budget(
            new BigDecimal("200.00"),
            YearMonth.of(2026, 11),
            food
        );
        assertEquals(
            new BigDecimal("120.00"),
            budget.calculateRemaining(transactions)
        );
    }

    @Test
    void shouldDetectExceededBudget() {
        Category food = new Category("Food");
        
        Transaction expense = new Transaction(
            "Groceries",
            new BigDecimal("230.00"),
            LocalDate.of(2026, 11, 10),
            TransactionType.EXPENSE,
            food
        );
        
        List<Transaction> transactions = List.of(expense);
        
        Budget budget = new Budget(
            new BigDecimal("200.00"),
            YearMonth.of(2026, 11),
            food
        );
        
        assertTrue(budget.isExceeded(transactions));
    }


    @Test
    void shouldNotDetectExceededBudgetWhenSpendingEqualsLimit() {
        Category food = new Category("Food");
        
        
        Transaction expense = new Transaction(
            "Groceries",
            new BigDecimal("200.00"),
            LocalDate.of(2026, 11, 10),
            TransactionType.EXPENSE,
            food
        );
        
        List<Transaction> transactions = List.of(expense);
        
        Budget budget = new Budget(
            new BigDecimal("200.00"),
            YearMonth.of(2026, 11),
            food
        );
        
        assertFalse(budget.isExceeded(transactions));
    }

    @Test
    void shouldRejectNullTransactionList() {
        Budget budget = new Budget(
            new BigDecimal("200.00"),
            YearMonth.of(2026, 11),
            new Category("Food")
        );
        assertThrows(
            IllegalArgumentException.class,
            () -> budget.calculateSpent(null)
        );
    }

    @Test
    void shouldRejectNullTransactionElement() {
        Budget budget = new Budget(
            new BigDecimal("200.00"),
            YearMonth.of(2026, 11),
            new Category("Food")
        );
        List<Transaction> transactions = new ArrayList<>();
        transactions.add(null);
        
        assertThrows(
            IllegalArgumentException.class,
            () -> budget.calculateSpent(transactions)
        );
    }

    @Test
    void shouldIgnoreExpensesFromAnotherMonth() {
        
        Budget budget = new Budget(
            new BigDecimal("200.00"),
            YearMonth.of(2026, 11),
            new Category("Food")
        );
        List<Transaction> transactions = new ArrayList<>();
        
        transactions.add(new Transaction(
            "Carrefour",
            new BigDecimal("50.00"),
            LocalDate.of(2026, 11, 10),
            TransactionType.EXPENSE,
            new Category("Food")
        ));

        transactions.add(new Transaction(
            "Grocery store",
            new BigDecimal("70.00"),
            LocalDate.of(2026, 12, 2),
            TransactionType.EXPENSE,
            new Category("Food")
        ));

        assertEquals(
            new BigDecimal("50.00"),
            budget.calculateSpent(transactions)
        );
    }

    @Test
    void shouldIgnoreExpensesFromAnotherCategory() {
        Budget budget = new Budget(
            new BigDecimal("200.00"),
            YearMonth.of(2026, 11),
            new Category("Food")
        );
        List<Transaction> transactions = new ArrayList<>();
        transactions.add(new Transaction(
            "Carrefour",
            new BigDecimal("50.00"),
            LocalDate.of(2026, 11, 10),
            TransactionType.EXPENSE,
            new Category("Food")
        ));
        transactions.add(new Transaction(
            "Uber",
            new BigDecimal("40.00"),
            LocalDate.of(2026, 11, 12),
            TransactionType.EXPENSE,
            new Category("Transport")
        ));
        assertEquals(
            new BigDecimal("50.00"),
            budget.calculateSpent(transactions)
        );
    }

    @Test
    void shouldAllowZeroSpendingLimit() {
        Budget budget = new Budget(
            BigDecimal.ZERO,
            YearMonth.of(2026, 11),
            new Category("Food")
        );
        assertEquals(BigDecimal.ZERO, budget.getSpendingLimit());
    }

    @Test
    void shouldDetectExceededBudgetWhenLimitIsZero() {
        Budget budget = new Budget(
            BigDecimal.ZERO,
            YearMonth.of(2026, 11),
            new Category("Food")
        );
        List<Transaction> transactions = new ArrayList<>();
        
        transactions.add(new Transaction(
            "Carrefour",
            new BigDecimal("10.00"),
            LocalDate.of(2026, 11, 10),
            TransactionType.EXPENSE,
            new Category("Food")
        ));
        assertTrue(budget.isExceeded(transactions));
    }
}



