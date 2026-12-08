
package service;

import java.util.List;
import model.Transaction;
import strategy.SpendingAnalysisStrategy;

public class SpendingAnalyzer {

    private final SpendingAnalysisStrategy strategy;

    public SpendingAnalyzer(SpendingAnalysisStrategy strategy) {
        if (strategy == null) {
            throw new IllegalArgumentException("Strategy cannot be null");
        }
        this.strategy = strategy;
    }

    public List<Transaction> analyzeTransactions(List<Transaction> transactions) {
        return strategy.analyze(transactions);
    }
}

