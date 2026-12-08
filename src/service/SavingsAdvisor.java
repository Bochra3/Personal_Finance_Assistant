

package service;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.YearMonth;
import java.util.ArrayList;
import java.util.List;

import model.Budget;
import model.FinancialGoal;
import model.Transaction;

public class SavingsAdvisor {

    public List<String> generateSuggestions(
            FinancialGoal goal,
            List<Budget> budgets,
            List<Transaction> transactions,
            YearMonth period) {

        // Validate inputs.
        if (goal == null) {
            throw new IllegalArgumentException(
                "Financial goal cannot be null"
            );
        }

        if (budgets == null) {
            throw new IllegalArgumentException(
                "Budget list cannot be null"
            );
        }

        if (transactions == null) {
            throw new IllegalArgumentException(
                "Transaction list cannot be null"
            );
        }

        if (period == null) {
            throw new IllegalArgumentException(
                "Period cannot be null"
            );
        }

        List<String> suggestions = new ArrayList<>();

        // Check whether the savings goal has been achieved.
        if (goal.isAchieved()) {
            suggestions.add(
                "Congratulations! You have achieved your savings goal: "
                + goal.getDescription() + "."
            );

            return suggestions;
        }

        // Remind the user about their savings goal.
        suggestions.add(
            "You still need "
            + goal.getRemainingAmount()
            + " to reach your goal: "
            + goal.getDescription() + "."
        );

        // Analyze budgets for the selected month.
        for (Budget budget : budgets) {

            if (budget == null) {
                throw new IllegalArgumentException(
                    "Budget list cannot contain null elements"
                );
            }

            // Ignore budgets belonging to another month.
            if (!budget.getPeriod().equals(period)) {
                continue;
            }

            BigDecimal spent = budget.calculateSpent(transactions);
            BigDecimal limit = budget.getSpendingLimit();

            // Handle a zero spending limit separately.
            if (limit.compareTo(BigDecimal.ZERO) == 0) {

                if (spent.compareTo(BigDecimal.ZERO) > 0) {
                    suggestions.add(
                        "Your " + budget.getCategory().getName()
                        + " budget has been exceeded. You spent "
                        + spent + " with a limit of " + limit + "."
                    );
                }

                continue;
            }

            // Calculate the percentage of the budget used.
            BigDecimal percentage = spent
                .multiply(new BigDecimal("100"))
                .divide(limit, 1, RoundingMode.HALF_UP);

            // Determine the appropriate recommendation.
            if (spent.compareTo(limit) > 0) {

                suggestions.add(
                    "Your " + budget.getCategory().getName()
                    + " budget has been exceeded. You spent "
                    + spent + " against a limit of " + limit
                    + " (" + percentage + "% used). "
                    + "Consider reviewing your expenses."
                );

            } else if (spent.compareTo(limit) == 0) {

                suggestions.add(
                    "Your " + budget.getCategory().getName()
                    + " budget has been fully used (100%). "
                    + "Avoid additional spending in this category "
                    + "for the rest of the month."
                );

            } else if (percentage.compareTo(new BigDecimal("90")) >= 0) {

                suggestions.add(
                    "Your " + budget.getCategory().getName()
                    + " budget has reached " + percentage
                    + "%. Only " + budget.calculateRemaining(transactions)
                    + " remains. Consider reviewing your expenses."
                );

            } else if (percentage.compareTo(new BigDecimal("80")) >= 0) {

                suggestions.add(
                    "Your " + budget.getCategory().getName()
                    + " budget is approaching its limit ("
                    + percentage + "% used)."
                );
            }
        }

        return suggestions;
    }
}
