
package service;

import java.math.BigDecimal;

import model.Account;
import model.Alert;
import model.AlertType;
import model.Budget;
import model.Transaction;
import model.TransactionType;

public class BudgetAlertService {

    public void checkBudgetAlerts(Account account, Transaction transaction) {

        if (account == null || transaction == null) {
            throw new IllegalArgumentException(
                "Account and transaction cannot be null"
            );
        }

        // Only expenses can affect a spending budget.
        if (transaction.getType() != TransactionType.EXPENSE) {
            return;
        }

        for (Budget budget : account.getBudgets()) {

            // Check whether this expense belongs to this budget.
            if (budget.getCategory().equals(transaction.getCategory())
                    && budget.getPeriod().equals(
                        java.time.YearMonth.from(transaction.getDate()))) {

                BigDecimal currentSpent =
                    budget.calculateSpent(account.getTransactions());

                // Calculate spending before this expense was added.
                BigDecimal previousSpent =
                    currentSpent.subtract(transaction.getAmount());

                // Create an alert only when spending crosses the limit.
                if (previousSpent.compareTo(budget.getSpendingLimit()) <= 0
                        && currentSpent.compareTo(
                            budget.getSpendingLimit()) > 0) {

                    String message =
                        "Your " + budget.getCategory().getName()
                        + " budget for " + budget.getPeriod()
                        + " has been exceeded. You spent "
                        + currentSpent + " against a limit of "
                        + budget.getSpendingLimit() + ".";

                    account.addAlert(
                        new Alert(message, AlertType.BUDGET_EXCEEDED)
                    );
                }
            }
        }
    }
}

