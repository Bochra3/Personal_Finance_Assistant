package model;

import java.math.BigDecimal;
import java.time.YearMonth;
import java.util.List;

public class Budget {
    private BigDecimal spendingLimit;
    private YearMonth period;
    private Category category;

    public Budget(BigDecimal spendingLimit, YearMonth period, Category category) {
        if (spendingLimit == null || spendingLimit.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("Spending limit cannot be null or negative");
        }
        if (period == null) {
            throw new IllegalArgumentException("Budget period cannot be null");
        }
        if (category == null) {
            throw new IllegalArgumentException("Budget category cannot be null");
        }
        this.spendingLimit = spendingLimit;
        this.period = period;
        this.category = category;
    }

    public BigDecimal calculateSpent(List<Transaction> transactions) {
        BigDecimal spent = BigDecimal.ZERO;
        if (transactions == null) {
            throw new IllegalArgumentException("Transaction list cannot be null");
        }
        for (Transaction t : transactions) {

            if (t == null) {
                throw new IllegalArgumentException("Transaction list cannot contain null elements");
            }

            boolean sameType = t.getType() == TransactionType.EXPENSE;
            boolean sameCategory = category.equals(t.getCategory());
            boolean samePeriod = YearMonth.from(t.getDate()).equals(period);
            if (sameType && sameCategory && samePeriod) {
                spent = spent.add(t.getAmount());
            }
        }
        return spent;
    }

    public BigDecimal calculateRemaining(List<Transaction> transactions) {
        return spendingLimit.subtract(calculateSpent(transactions));
    }

    public boolean isExceeded(List<Transaction> transactions) {
        return calculateSpent(transactions).compareTo(spendingLimit) > 0;
    }

    public BigDecimal getSpendingLimit() {
        return spendingLimit;
    }
    public YearMonth getPeriod() {
        return period;
    }
    public Category getCategory() {
        return category;
    }
}
