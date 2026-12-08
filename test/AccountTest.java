package test;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

import model.Account;
import model.Category;
import model.Transaction;
import model.TransactionType;

public class AccountTest {

    @Test
    void shouldReturnInitialBalance() {

        Account account = new Account(
            "Sarah",
            new BigDecimal("500.00")
        );

        assertEquals(
            new BigDecimal("500.00"),
            account.getBalance()
        );
    }

    @Test
    void shouldAddIncomeToBalance() {
        Account account = new Account(
            "Sarah",
            new BigDecimal("500.00")
        );
        Transaction income = new Transaction(
            "Salary",
            new BigDecimal("100.00"),
            LocalDate.of(2026, 11, 24),
            TransactionType.INCOME,
            new Category("Salary")
        );
        
        account.addTransaction(income);
        assertEquals(
            new BigDecimal("600.00"),
            account.getBalance()
        );
    }

    @Test
    void shouldSubtractExpenseFromBalance() {
        Account account = new Account(
            "Sarah",
            new BigDecimal("500.00")
        );
        Transaction expense = new Transaction(
            "Groceries",
            new BigDecimal("50.00"),
            LocalDate.of(2026, 11, 24),
            TransactionType.EXPENSE,
            new Category("Food")
        );
        account.addTransaction(expense);
        
        assertEquals(
            new BigDecimal("450.00"),
            account.getBalance()
        );
    }

    @Test
    void shouldRejectNullTransaction() {
        Account account = new Account(
            "Sarah",
            new BigDecimal("500.00")
        );
        assertThrows(
            IllegalArgumentException.class,
            () -> account.addTransaction(null)
        );
    }


    @Test
    void shouldRejectDuplicateTransaction() {
        Account account = new Account(
            "Sarah",
            new BigDecimal("500.00")
        );
        
        Transaction transaction = new Transaction(
            "Carrefour",
            new BigDecimal("50.00"),
            LocalDate.of(2026, 11, 24),
            TransactionType.EXPENSE,
            new Category("Food")
        );
        
        account.addTransaction(transaction);
        assertThrows(
            IllegalArgumentException.class,
            () -> account.addTransaction(transaction)
        );
    }

    @Test
    void shouldProtectInternalTransactionList() {
        Account account = new Account(
            "Sarah",
            new BigDecimal("500.00")
        );
        
        Transaction transaction = new Transaction(
            "Carrefour",
            new BigDecimal("50.00"),
            LocalDate.of(2026, 11, 24),
            TransactionType.EXPENSE,
            new Category("Food")
        );
        
        account.addTransaction(transaction);
        
        List<Transaction> retrievedTransactions = account.getTransactions();
        
        retrievedTransactions.clear();
        
        assertEquals(1, account.getTransactions().size());
    }
}
