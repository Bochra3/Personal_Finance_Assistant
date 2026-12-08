
package test;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.YearMonth;
import java.util.List;

import model.Budget;
import model.Category;
import model.FinancialGoal;
import model.Transaction;
import model.TransactionType;
import service.SavingsAdvisor;

public class SavingsAdvisorTest {

    private final SavingsAdvisor advisor = new SavingsAdvisor();

    private final YearMonth period = YearMonth.of(2026, 11);

    private FinancialGoal createGoal() {
        return new FinancialGoal(
            "Laptop",
            new BigDecimal("1000.00"),
            new BigDecimal("200.00")
        );
    }

    private Budget createBudget(String limit) {
        return new Budget(
            new BigDecimal(limit),
            period,
            new Category("Food")
        );
    }

    private Transaction createExpense(String amount) {
        return new Transaction(
            "Groceries",
            new BigDecimal(amount),
            LocalDate.of(2026, 11, 15),
            TransactionType.EXPENSE,
            new Category("Food")
        );
    }

    @Test
    void shouldCongratulateUserWhenGoalIsAchieved() {

        FinancialGoal goal = new FinancialGoal(
            "Laptop",
            new BigDecimal("1000.00"),
            new BigDecimal("1000.00")
        );

        List<String> suggestions = advisor.generateSuggestions(
            goal,
            List.of(),
            List.of(),
            period
        );

        assertEquals(1, suggestions.size());
        assertTrue(suggestions.get(0).contains("Congratulations"));
    }

    @Test
    void shouldRemindUserAboutRemainingGoalAmount() {

        List<String> suggestions = advisor.generateSuggestions(
            createGoal(),
            List.of(),
            List.of(),
            period
        );

        assertTrue(suggestions.get(0).contains("800.00"));
    }

    @Test
    void shouldNotWarnWhenBudgetUsageIsBelow80Percent() {

        Budget budget = createBudget("300.00");
        List<Transaction> transactions = List.of(
            createExpense("150.00")
        );

        List<String> suggestions = advisor.generateSuggestions(
            createGoal(),
            List.of(budget),
            transactions,
            period
        );

        assertEquals(1, suggestions.size());
    }

    @Test
    void shouldWarnWhenBudgetUsageReaches80Percent() {

        Budget budget = createBudget("300.00");
        List<Transaction> transactions = List.of(
            createExpense("240.00")
        );

        List<String> suggestions = advisor.generateSuggestions(
            createGoal(),
            List.of(budget),
            transactions,
            period
        );

        assertTrue(
            suggestions.stream().anyMatch(
                s -> s.contains("approaching its limit")
            )
        );
    }

    @Test
    void shouldSuggestReviewingExpensesWhenUsageReaches90Percent() {

        Budget budget = createBudget("300.00");
        List<Transaction> transactions = List.of(
            createExpense("270.00")
        );

        List<String> suggestions = advisor.generateSuggestions(
            createGoal(),
            List.of(budget),
            transactions,
            period
        );

        assertTrue(
            suggestions.stream().anyMatch(
                s -> s.contains("Only") && s.contains("remains")
            )
        );
    }

    @Test
    void shouldWarnWhenBudgetIsFullyUsed() {

        Budget budget = createBudget("300.00");
        List<Transaction> transactions = List.of(
            createExpense("300.00")
        );

        List<String> suggestions = advisor.generateSuggestions(
            createGoal(),
            List.of(budget),
            transactions,
            period
        );

        assertTrue(
            suggestions.stream().anyMatch(
                s -> s.contains("fully used")
            )
        );
    }

    @Test
    void shouldWarnWhenBudgetIsExceeded() {

        Budget budget = createBudget("300.00");
        List<Transaction> transactions = List.of(
            createExpense("350.00")
        );

        List<String> suggestions = advisor.generateSuggestions(
            createGoal(),
            List.of(budget),
            transactions,
            period
        );

        assertTrue(
            suggestions.stream().anyMatch(
                s -> s.contains("exceeded")
            )
        );
    }

    @Test
    void shouldIgnoreBudgetsFromAnotherMonth() {

        Budget decemberBudget = new Budget(
            new BigDecimal("300.00"),
            YearMonth.of(2026, 12),
            new Category("Food")
        );

        List<Transaction> transactions = List.of(
            createExpense("350.00")
        );

        List<String> suggestions = advisor.generateSuggestions(
            createGoal(),
            List.of(decemberBudget),
            transactions,
            period
        );

        assertEquals(1, suggestions.size());
    }

    @Test
    void shouldHandleZeroBudgetLimitWhenThereIsSpending() {

        Budget budget = createBudget("0.00");
        List<Transaction> transactions = List.of(
            createExpense("50.00")
        );

        List<String> suggestions = advisor.generateSuggestions(
            createGoal(),
            List.of(budget),
            transactions,
            period
        );

        assertTrue(
            suggestions.stream().anyMatch(
                s -> s.contains("exceeded")
            )
        );
    }

    @Test
    void shouldNotWarnForZeroBudgetLimitWhenThereIsNoSpending() {

        Budget budget = createBudget("0.00");

        List<String> suggestions = advisor.generateSuggestions(
            createGoal(),
            List.of(budget),
            List.of(),
            period
        );

        assertEquals(1, suggestions.size());
    }

    @Test
    void shouldRejectNullGoal() {

        assertThrows(
            IllegalArgumentException.class,
            () -> advisor.generateSuggestions(
                null,
                List.of(),
                List.of(),
                period
            )
        );
    }

    @Test
    void shouldRejectNullBudgetList() {

        assertThrows(
            IllegalArgumentException.class,
            () -> advisor.generateSuggestions(
                createGoal(),
                null,
                List.of(),
                period
            )
        );
    }

    @Test
    void shouldRejectNullTransactionList() {

        assertThrows(
            IllegalArgumentException.class,
            () -> advisor.generateSuggestions(
                createGoal(),
                List.of(),
                null,
                period
            )
        );
    }

    @Test
    void shouldRejectNullPeriod() {

        assertThrows(
            IllegalArgumentException.class,
            () -> advisor.generateSuggestions(
                createGoal(),
                List.of(),
                List.of(),
                null
            )
        );
    }
}

