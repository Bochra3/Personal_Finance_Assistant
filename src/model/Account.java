package model;

import java.math.BigDecimal;
import java.util.List;
import java.util.ArrayList;

public class Account {
    private String accountHolder;
    private BigDecimal initialBalance;
    private List<Transaction> transactions;
    private List<Budget> budgets;
    private List<FinancialGoal> financialGoals;
    private List<Alert> alerts;

    public Account(String accountHolder, BigDecimal initialBalance) {
        if (accountHolder == null || accountHolder.isBlank()) {
            throw new IllegalArgumentException("Account holder cannot be empty");
        }
        this.accountHolder = accountHolder.trim();
        if (initialBalance == null || initialBalance.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("Initial balance cannot be null or negative");
        }
        this.initialBalance = initialBalance;
        this.transactions = new ArrayList<>();
        this.budgets = new ArrayList<>();
        this.financialGoals = new ArrayList<>();
        this.alerts = new ArrayList<>();
    }

    public void addTransaction(Transaction transaction) {
        if (transaction == null) {
            throw new IllegalArgumentException("Transaction cannot be null");
        }
        if (transactions.contains(transaction)) {
            throw new IllegalArgumentException("Transaction already exists in this account");
        }
        transactions.add(transaction);
    }

    public void addBudget(Budget budget) {
        if (budget == null) {
            throw new IllegalArgumentException("Budget cannot be null");

        }
        if (budgets.contains(budget)) {
            throw new IllegalArgumentException("Budget already exists in this account");
        }
        budgets.add(budget);
    }
    
    public List<Budget> getBudgets() {
        return new ArrayList<>(budgets);
    }

    public void addFinancialGoal(FinancialGoal goal) {
        if (goal == null) {
            throw new IllegalArgumentException("Financial goal cannot be null");

        }


        if (financialGoals.contains(goal)) {
    
            throw new IllegalArgumentException("Financial goal already exists in this account");

        }


        financialGoals.add(goal);
    }

    public List<FinancialGoal> getFinancialGoals() {

        return new ArrayList<>(financialGoals);
    }


    public BigDecimal getBalance() {
        BigDecimal balance = initialBalance;
        for (Transaction t : transactions) {
            if (t.getType() == TransactionType.INCOME) {
                balance = balance.add(t.getAmount());
            } else if (t.getType() == TransactionType.EXPENSE) {
                balance = balance.subtract(t.getAmount());
            }
        }
        return balance;
    }

    public void addAlert(Alert alert) {

        if (alert == null) {
            throw new IllegalArgumentException("Alert cannot be null");

        }


        if (alerts.contains(alert)) {
    
            throw new IllegalArgumentException("Alert already exists in this account");

        }


        alerts.add(alert);
    }

    public List<Alert> getAlerts() {

        return new ArrayList<>(alerts);
    }

    public List<Transaction> getTransactions() {
        return new ArrayList<>(transactions);
    }

    public String getAccountHolder() {
        return accountHolder;
    }
    public BigDecimal getInitialBalance() {
        return initialBalance;
    }
}
