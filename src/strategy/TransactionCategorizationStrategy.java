package strategy;

import model.Category;
import model.Transaction;

public interface TransactionCategorizationStrategy {
 
    Category categorize(Transaction transaction);
}

