package strategy;

import java.math.BigDecimal;
import java.util.List;
import java.util.ArrayList;

import model.Transaction;
import model.TransactionType;

public class ThresholdAnalysis implements SpendingAnalysisStrategy {

    private BigDecimal threshold;

    public ThresholdAnalysis(BigDecimal threshold) {
        setThreshold(threshold);
    }

    public void setThreshold(BigDecimal threshold) {
        if (threshold == null || threshold.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("Threshold cannot be null or negative");
        }
        this.threshold = threshold;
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

            if (transaction.getType() == TransactionType.EXPENSE
                    && transaction.getAmount().compareTo(threshold) > 0) {
                unusualTransactions.add(transaction);
            }
        }

        return unusualTransactions;
    }
}
