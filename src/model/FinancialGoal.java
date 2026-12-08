package model;

import java.math.BigDecimal;

public class FinancialGoal {

    private String description;
    private BigDecimal targetAmount;
    private BigDecimal savedAmount;

    // Constructor
    public FinancialGoal(String description, BigDecimal targetAmount, BigDecimal savedAmount) {
        if (description == null || description.isBlank()) {
            throw new IllegalArgumentException("Goal description cannot be empty");
        }
        this.description = description.trim();
        if (targetAmount == null || targetAmount.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("Target amount must be greater than zero");
        }
        this.targetAmount = targetAmount;
        if (savedAmount == null ||savedAmount.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("Saved amount cannot be null or negative");
        }
        this.savedAmount = savedAmount;
    }


    // Method
    public BigDecimal getRemainingAmount() {
        BigDecimal remaining = targetAmount.subtract(savedAmount);
        if (remaining.compareTo(BigDecimal.ZERO) < 0) {
            return BigDecimal.ZERO;
        }
        return remaining;
    }
    public boolean isAchieved() {
        return savedAmount.compareTo(targetAmount) >= 0;
    }
    public void addSavings(BigDecimal amount) {
        if (amount == null || amount.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("Savings amount must be greater than zero");
        }
        savedAmount = savedAmount.add(amount);
    }

    public String getDescription() {
        return description;
    }
    public BigDecimal getTargetAmount() {
        return targetAmount;
    }
    public BigDecimal getSavedAmount() {
        return savedAmount;
    }

} 

