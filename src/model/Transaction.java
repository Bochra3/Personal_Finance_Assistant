package model;

import java.math.BigDecimal;
import java.time.LocalDate;

public class Transaction {
    private String description;
    private BigDecimal amount;
    private LocalDate date;
    private TransactionType type;
    private Category category;

    public Transaction(String description, BigDecimal amount, LocalDate date, TransactionType type, Category category) {
        if (description == null || description.isBlank()) {
            throw new IllegalArgumentException("Description cannot be empty");
        }
        this.description = description.trim();
        if (amount == null || amount.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("Amount must be greater than zero");
        }
        this.amount = amount;
        if (date == null) {
            throw new IllegalArgumentException("Transaction date cannot be null");
        }
        this.date = date;
        if (type == null) {
            throw new IllegalArgumentException("Transaction type cannot be null");
        }
        this.type = type;
        this.category = category;
    }

    public BigDecimal getAmount() {
        return amount;
    }

    public TransactionType getType() {
        return type;
    }

    public String getDescription() {
        return description;
    }

    public void setCategory(Category category) {
        if (category == null) {
            throw new IllegalArgumentException("Category cannot be null");
        }
        this.category = category;
    }

    public LocalDate getDate() {
        return date;
    }

    public Category getCategory() {
        return category;
    }
}
