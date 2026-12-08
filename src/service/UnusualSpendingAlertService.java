
package service;

import java.util.List;

import model.Account;
import model.Alert;
import model.AlertType;
import model.Transaction;

public class UnusualSpendingAlertService {

    private final SpendingAnalyzer spendingAnalyzer;

    public UnusualSpendingAlertService(SpendingAnalyzer spendingAnalyzer) {
        if (spendingAnalyzer == null) {
            throw new IllegalArgumentException(
                "Spending analyzer cannot be null"
            );
        }

        this.spendingAnalyzer = spendingAnalyzer;
    }

    public void checkUnusualTransactions(Account account) {

        if (account == null) {
            throw new IllegalArgumentException(
                "Account cannot be null"
            );
        }

        // Detect unusual transactions using the selected strategy.
        List<Transaction> unusualTransactions =
            spendingAnalyzer.analyzeTransactions(account.getTransactions());

        // Create an alert for each unusual transaction.
        for (Transaction transaction : unusualTransactions) {

            boolean alertAlreadyExists = false;

            // Avoid creating duplicate alerts for the same transaction.
            for (Alert existingAlert : account.getAlerts()) {

                if (existingAlert.getType() == AlertType.UNUSUAL_TRANSACTION
                        && existingAlert.getRelatedTransaction() == transaction) {

                    alertAlreadyExists = true;
                    break;
                }
            }

            if (!alertAlreadyExists) {

                String message =
                    "This transaction may be unusual: "
                    + transaction.getDescription()
                    + " (" + transaction.getAmount() + "). "
                    + "Please review whether you recognize it.";

                Alert alert = new Alert(
                    message,
                    AlertType.UNUSUAL_TRANSACTION,
                    transaction
                );

                account.addAlert(alert);
            }
        }
    }
}

