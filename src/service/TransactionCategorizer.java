package service;

import model.Transaction;
import model.Category;
import strategy.TransactionCategorizationStrategy;

public class TransactionCategorizer {
 
    private TransactionCategorizationStrategy strategy;
 
    public TransactionCategorizer(TransactionCategorizationStrategy strategy) {
        setStrategy(strategy);
    }
 
    public void setStrategy(TransactionCategorizationStrategy strategy) {
 
        if (strategy == null) {
            throw new IllegalArgumentException("Strategy cannot be null");
        }
 
        this.strategy = strategy;
    }
 
    public void categorizeAndAssign(Transaction transaction) {
 
        if (transaction == null) {
            throw new IllegalArgumentException("Transaction cannot be null");
        }
 
        Category category = strategy.categorize(transaction);
 
        if (category == null) {
            throw new IllegalStateException("Category cannot be null");
        }
 
        transaction.setCategory(category);
    }
}
