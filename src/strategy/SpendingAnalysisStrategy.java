package strategy;

import java.util.List;
import model.Transaction;

public interface SpendingAnalysisStrategy {

    List<Transaction> analyze(List<Transaction> transactions);

}
