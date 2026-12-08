
package strategy;

import model.Category;
import model.Transaction;

public class KeywordCategorization implements TransactionCategorizationStrategy {

    @Override
    public Category categorize(Transaction transaction) {

        if (transaction == null) {
            throw new IllegalArgumentException("Transaction cannot be null");
        }

        String description = transaction.getDescription().toLowerCase();

        if (description.contains("carrefour") ||
            description.contains("grocery") ||
            description.contains("restaurant") ||
            description.contains("cafe") ||
            description.contains("food") ||
            description.contains("monoprix") ||
            description.contains("aziza")) {

            return new Category("Food");
        }

        if (description.contains("uber") ||
            description.contains("taxi") ||
            description.contains("bus") ||
            description.contains("transport") ||
            description.contains("indrive") ||
            description.contains("metro")) {

            return new Category("Transport");
        }

        if (description.contains("netflix") ||
            description.contains("spotify") ||
            description.contains("cinema") ||
            description.contains("workshop") ||
            description.contains("park") ||
            description.contains("karaoke")) {

            return new Category("Entertainment");
        }

        return new Category("Other");
    }
}
