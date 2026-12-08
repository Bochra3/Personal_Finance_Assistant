
package strategy;

import java.math.BigDecimal;
import java.util.Map;
import java.util.HashMap;
import java.util.List;
import java.util.ArrayList;

import model.Category;
import model.Transaction;
import model.TransactionType;

public class CategoryAnalysis implements SpendingAnalysisStrategy {

    private final Map<Category, BigDecimal> usualSpending;

    public CategoryAnalysis(Map<Category, BigDecimal> usualSpending) {

        if (usualSpending == null) {
            throw new IllegalArgumentException("Usual spending map cannot be null");
        }

        for (Map.Entry<Category, BigDecimal> entry : usualSpending.entrySet()) {

            if (entry.getKey() == null) {
                throw new IllegalArgumentException("Category cannot be null");
            }

            if (entry.getValue() == null ||
                    entry.getValue().compareTo(BigDecimal.ZERO) < 0) {
                throw new IllegalArgumentException(
                    "Usual spending cannot be null or negative"
                );
            }
        }

        this.usualSpending = new HashMap<>(usualSpending);
    }

    @Override
    public List<Transaction> analyze(List<Transaction> transactions) {

        if (transactions == null) {
            throw new IllegalArgumentException("Transaction list cannot be null");
        }

        List<Transaction> unusualTransactions = new ArrayList<>();

        for (Transaction transaction : transactions) {

            if (transaction == null) {
                throw new IllegalArgumentException("Transaction cannot be null");
            }

            if (transaction.getType() == TransactionType.EXPENSE) {

                BigDecimal usualAmount =
                        usualSpending.get(transaction.getCategory());

                if (usualAmount != null) {

                    if (transaction.getAmount().compareTo(usualAmount) > 0) {
                        unusualTransactions.add(transaction);
                    }
                }
            }
        }

        return unusualTransactions;
    }
}
