package strategy;

import model.Category;
import model.Transaction;

public class ManualCategorization implements TransactionCategorizationStrategy {
 
    private final Category selectedCategory;
 
    public ManualCategorization(Category selectedCategory) {
 
        if (selectedCategory == null) {
            throw new IllegalArgumentException("Category cannot be null");
        }
 
        this.selectedCategory = selectedCategory;
    }
 
    @Override
    public Category categorize(Transaction transaction) {
 
        if (transaction == null) {
            throw new IllegalArgumentException("Transaction cannot be null");
        }
 
        return selectedCategory;
    }
}

