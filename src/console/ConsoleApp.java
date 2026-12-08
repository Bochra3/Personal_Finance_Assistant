
package console;



import java.math.BigDecimal;
import java.time.YearMonth;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import model.Account;
import model.Transaction;
import model.TransactionType;
import model.Category;
import model.Budget;
import model.Alert;
import model.AlertType;
import model.ReviewStatus;
import model.FinancialGoal;



import strategy.TransactionCategorizationStrategy;
import strategy.ManualCategorization;
import strategy.KeywordCategorization;
import strategy.ThresholdAnalysis;
import strategy.CategoryAnalysis;


import service.TransactionCategorizer;
import service.UnusualSpendingAlertService;

import service.BudgetAlertService;
import service.SpendingAnalyzer;
import service.SavingsAdvisor;




public class ConsoleApp {

    private final InputHelper input;
    private Account account;
    private final BudgetAlertService budgetAlertService = new BudgetAlertService();
    private UnusualSpendingAlertService unusualSpendingAlertService;

    // Constructor
    public ConsoleApp(InputHelper input) {
        this.input = input;
    }

    // Start the application
    public void run() {
        while (true) {
            if (account == null) {
                displayMainMenu();
                int choice = input.readIntInRange("Choose an option: ", 1, 2);
                if (choice == 1) {
                    createAccount();
                } else {
                    System.out.println("Goodbye!");
                    break;
                }
            } else {
                displayAccountMenu();
                int choice = input.readIntInRange("Choose an option: ", 1, 5);
                switch (choice) {
                    case 1:
                        manageTransactions();
                        break;
                    case 2:
                        manageBudgets();
                        break;
                    case 3:
                        manageFinancialGoals();
                        break;
                    case 4:
                        manageAlerts();
                        break;
                    case 5:
                        System.out.println("Goodbye!");
                        return;
                    }
                }
            }
        }

    // Display the main menu
    private void displayMainMenu() {
        System.out.println("\n===== PERSONAL FINANCE APP =====");
        System.out.println("1. Create account");
        System.out.println("2. Exit");
    }
    
    private void createAccount() {
        
        if (account != null) {
            System.out.println("An account already exists!");
            return;
        }
        
        System.out.println("\n===== CREATE ACCOUNT =====");
        
        String name = input.readName("Enter account holder's name: ");
        
        java.math.BigDecimal balance = input.readAmount(
            "Enter initial balance: ",
            true
        );
        
        account = new Account(name, balance);
        
        System.out.println("\nAccount created successfully!");
        System.out.println("Account holder: " + account.getAccountHolder());
        System.out.println("Initial balance: " + account.getInitialBalance());
    }

    private void displayAccountMenu() {
        System.out.println("\n===== PERSONAL FINANCE APP =====");
        System.out.println("Welcome, " + account.getAccountHolder() + "!");
        System.out.println("Current balance: " + account.getBalance());
        System.out.println("1. Manage Transactions");
        System.out.println("2. Manage Budgets");
        System.out.println("3. Manage Financial Goals");
        System.out.println("4. Manage Alerts");
        System.out.println("5. Exit");
    }


    private void manageTransactions() {
        boolean inTransactionMenu = true;
        
        while (inTransactionMenu) {
            System.out.println("\n===== TRANSACTION MANAGEMENT =====");
            System.out.println("1. Add Expense");
            System.out.println("2. Add Income");
            System.out.println("3. View Transactions");
            System.out.println("4. Back to Main Menu");
            
            int choice = input.readIntInRange("Choose an option: ", 1, 4);
            
            switch (choice) {
                case 1:
                    addExpense();
                    break;
                case 2:
                    addIncome();
                    break;
                case 3:
                    viewTransactions();
                    break;
                case 4:
                    inTransactionMenu = false;
                    break;
                }
            }
        }

        private void manageBudgets() {
            boolean inBudgetMenu = true;
            while (inBudgetMenu) {
                System.out.println("\n===== BUDGET MANAGEMENT =====");
                System.out.println("1. Create Budget");
                System.out.println("2. View Budgets");
                System.out.println("3. Back to Main Menu");
                
                int choice = input.readIntInRange("Choose an option: ", 1, 3);
                
                switch (choice) {
                    case 1:
                        createBudget();
                        break;
                    case 2:
                        viewBudgets();
                        break;
                    case 3:
                        inBudgetMenu = false;
                        break;
                    }
                }
        }

        private void manageAlerts() {
            boolean inAlertMenu = true;
            
            while (inAlertMenu) {
                
                System.out.println("\n===== MANAGE ALERTS =====");
                System.out.println("1. View Notifications");
                System.out.println("2. Review Unusual Transactions");
                System.out.println("3. Configure Unusual Spending Detection");
                System.out.println("4. Back to Main Menu");
                
                int choice = input.readIntInRange(
                    "Choose an option: ", 1, 4
                );
                
                switch (choice) {
                    case 1:
                        viewAlerts();
                        break;
                        
                    case 2:
                        reviewUnusualTransaction();
                        break;
                    case 3:
                        configureUnusualSpendingDetection();
                        break;
                    case 4:
                        inAlertMenu = false;
                        break;
                }
            }
        }

        private void manageFinancialGoals() {
            boolean inGoalMenu = true;
            
            while (inGoalMenu) {
                System.out.println("\n===== FINANCIAL GOALS =====");
                System.out.println("1. Create Financial Goal");
                System.out.println("2. View Financial Goals");
                System.out.println("3. Add Savings to a Goal");
                System.out.println("4. Get Savings Suggestions");
                System.out.println("5. Back to Main Menu");
                
                int choice = input.readIntInRange("Choose an option: ", 1, 5);
                
                switch (choice) {
                    case 1:
                        createFinancialGoal();
                        break;
                    case 2:
                        viewFinancialGoals();
                        break;
                    case 3:
                        addSavingsToGoal();
                        break;
                    case 4:
                        getSavingsSuggestions();
                        break;
                    case 5:
                        inGoalMenu = false;
                        break;
                }
            }
        }
        

        
        private void addExpense() {
            System.out.println("\n===== ADD EXPENSE =====");
            String description = input.readNonEmptyString(
                "Enter expense description: "
            );
            
            BigDecimal amount = input.readAmount(
                "Enter expense amount: ",
                false
            );
            
            System.out.println("\nChoose categorization method:");
            System.out.println("1. Automatic (Keyword-based)");
            System.out.println("2. Manual");
            
            int method = input.readIntInRange("Your choice: ", 1, 2);
            
            TransactionCategorizationStrategy strategy;
            
            if (method == 1) {
                strategy = new KeywordCategorization();
            } else {
                Category category = selectCategory();
                strategy = new ManualCategorization(category);
            }
            Transaction expense = new Transaction(
                description,
                amount,
                input.readDate("Enter transaction date (YYYY-MM-DD): "),
                TransactionType.EXPENSE,
                new Category("Other")
            );
            
            TransactionCategorizer categorizer = new TransactionCategorizer(strategy);
            categorizer.categorizeAndAssign(expense);
            account.addTransaction(expense);
            budgetAlertService.checkBudgetAlerts(account, expense);
            if (unusualSpendingAlertService != null) {
                unusualSpendingAlertService.checkUnusualTransactions(account);
}
            
            System.out.println("\nExpense added successfully!");
            System.out.println("Description: " + expense.getDescription());
            System.out.println("Amount: " + expense.getAmount());
            System.out.println("Category: " + expense.getCategory().getName());
            System.out.println("Date: " + expense.getDate());
            input.pressEnterToContinue();
        }

        private Category selectCategory() {
            System.out.println("\nSelect a category:");
            System.out.println("1. Food");
            System.out.println("2. Transport");
            System.out.println("3. Entertainment");
            System.out.println("4. Other");
            
            int choice = input.readIntInRange("Your choice: ", 1, 4);
            
            switch (choice) {
                case 1:
                    return new Category("Food");
                case 2:
                    return new Category("Transport");
                case 3:
                    return new Category("Entertainment");
                default:
                    return new Category("Other");
                }
        }

        private void addIncome() {
            System.out.println("\n===== ADD INCOME =====");
            String description = input.readNonEmptyString(
                "Enter income description: "
            );
            
            BigDecimal amount = input.readAmount(
                "Enter income amount: ",
                false
            );
            Transaction income = new Transaction(
                description,
                amount,
                input.readDate("Enter transaction date (YYYY-MM-DD): "),
                TransactionType.INCOME,
                null
            );
            
            account.addTransaction(income);
            
            System.out.println("\nIncome added successfully!");
            System.out.println("Description: " + income.getDescription());
            System.out.println("Amount: " + income.getAmount());
            System.out.println("Date: " + income.getDate());
            System.out.println("Updated balance: " + account.getBalance());
            input.pressEnterToContinue();
        }


        private void viewTransactions() {
            System.out.println("\n===== ALL TRANSACTIONS =====");
            
            if (account.getTransactions().isEmpty()) {
                System.out.println("No transactions recorded yet.");
                input.pressEnterToContinue();
                return;
            }
            
            for (Transaction transaction : account.getTransactions()) {
                System.out.println("----------------------------");
                System.out.println("Description: " + transaction.getDescription());
                System.out.println("Type: " + transaction.getType());
                System.out.println("Amount: " + transaction.getAmount());
                if (transaction.getCategory() != null) {
                    System.out.println("Category: " + transaction.getCategory().getName());
                } else {
                    System.out.println("Category: N/A");
                }
                
                System.out.println("Date: " + transaction.getDate());
            }
            
            System.out.println("----------------------------");
            System.out.println("Current balance: " + account.getBalance());
            input.pressEnterToContinue();
        }

        //-----------------------------------------------------

        private void createBudget() {
            System.out.println("\n===== CREATE BUDGET =====");
            
            // Select the category
            Category category = selectCategory();
            
            // Enter the spending limit
            BigDecimal limit = input.readAmount(
                "Enter spending limit: ",
                true
            );
            
            // Enter the budget period
            int month = input.readIntInRange(
                "Enter month (1-12): ",
                1,
                12
            );
            
            int year = input.readIntInRange(
                "Enter year: ",
                2000,
                2100
            );
            
            YearMonth period = YearMonth.of(year, month);
            
            // Check whether this budget already exists
            for (Budget existingBudget : account.getBudgets()) {
                
                if (existingBudget.getCategory().equals(category)
                    && existingBudget.getPeriod().equals(period)) {
                
                        System.out.println(
                            "\nA budget already exists for this category and period."
                        );
                        
                        input.pressEnterToContinue();
                        return;
                    }
                }
                
            // Create and store the budget
            Budget budget = new Budget(limit, period, category);
            account.addBudget(budget);
                
            System.out.println("\nBudget created successfully!");
            System.out.println("Category: " + category.getName());
            System.out.println("Spending limit: " + budget.getSpendingLimit());
            System.out.println("Period: " + budget.getPeriod());
            input.pressEnterToContinue();
        }

        private void viewBudgets() {
            System.out.println("\n===== YOUR BUDGETS =====");
            
            if (account.getBudgets().isEmpty()) {
                System.out.println("No budgets created yet.");
                input.pressEnterToContinue();
                return;
            }
            
            for (Budget budget : account.getBudgets()) {
                System.out.println("\n----------------------------");
                System.out.println("Category: " + budget.getCategory().getName());
                System.out.println("Period: " + budget.getPeriod());
                System.out.println("Spending limit: " + budget.getSpendingLimit());
            
            // Calculate the amount spent
            BigDecimal spent = budget.calculateSpent(account.getTransactions());
            System.out.println("Amount spent: " + spent);
            
            // Calculate the remaining budget
            BigDecimal remaining = budget.calculateRemaining(
                account.getTransactions()
            );
            
            if (budget.isExceeded(account.getTransactions())) {
                
                System.out.println("Status: BUDGET EXCEEDED");
                System.out.println("Amount over budget: " + remaining.abs());
            } else {
                System.out.println("Status: Within budget");
                System.out.println("Remaining budget: " + remaining);
            }
        
        }
        System.out.println("\n----------------------------");
        input.pressEnterToContinue();
    }
    //-------------------------------------------------
    
    private void viewAlerts() {
        System.out.println("\n===== YOUR ALERTS =====");
        
        if (account.getAlerts().isEmpty()) {
            System.out.println("You have no alerts.");
            input.pressEnterToContinue();
            return;
        }
        // Display all alerts
        for (int i = 0; i < account.getAlerts().size(); i++) {
            Alert alert = account.getAlerts().get(i);
            
            System.out.println("\n----------------------------");
            System.out.println("Alert #" + (i + 1));
            System.out.println("Type: " + alert.getType());
            System.out.println("Message: " + alert.getMessage());
            System.out.println("Date: " + alert.getDate());
            
            if (alert.isRead()) {
                System.out.println("Status: Read");
            } else {
                System.out.println("Status: Unread");
            }
            if (alert.getType() == AlertType.UNUSUAL_TRANSACTION) {
                System.out.println(
                    "Transaction review: " + alert.getReviewStatus()
                );
            }
        }
        
        System.out.println("\n----------------------------");
        int choice = input.readIntInRange(
            "Enter alert number to mark as read (0 to return): ",
            0,
            account.getAlerts().size()
        );
        
        if (choice == 0) {
            return;
        }
        
        Alert selectedAlert = account.getAlerts().get(choice - 1);
        selectedAlert.markAsRead();
        System.out.println("Alert marked as read.");
        input.pressEnterToContinue();
    }

    private void configureUnusualSpendingDetection() {
        System.out.println("\n===== CONFIGURE UNUSUAL SPENDING DETECTION =====");
        
        System.out.println("1. Use a fixed expense threshold");
        System.out.println("2. Set usual spending amounts by category");
        System.out.println("3. Back");
        
        int choice = input.readIntInRange("Choose an option: ", 1, 3);
        
        if (choice == 3) {
            return;
        }
        
        SpendingAnalyzer analyzer;
        
        if (choice == 1) {
            
            BigDecimal threshold = input.readAmount(
                "Enter the expense threshold: ", true
            );
            
            analyzer = new SpendingAnalyzer(
                new ThresholdAnalysis(threshold)
            );
        } else {
            Map<Category, BigDecimal> usualSpending = new HashMap<>();
            
            Category[] categories = {
                new Category("Food"),
                new Category("Transport"),
                new Category("Entertainment"),
                new Category("Other")
            };
            for (Category category : categories) {
                
                System.out.println("\n" + category.getName());
                System.out.println("1. Configure this category");
                System.out.println("2. Skip this category");
                
                int categoryChoice = input.readIntInRange(
                    "Choose an option: ", 1, 2
                );
                
                if (categoryChoice == 1) {
                    
                    BigDecimal usualAmount = input.readAmount(
                        "Enter the usual expense amount: ", true
                    );
                    
                    usualSpending.put(category, usualAmount);
                }
            }
            
            if (usualSpending.isEmpty()) {
                System.out.println(
                    "\nYou must configure at least one category."
                );
                input.pressEnterToContinue();
                return;
            }
            
            analyzer = new SpendingAnalyzer(
                new CategoryAnalysis(usualSpending)
            );
        }
        
        unusualSpendingAlertService = new UnusualSpendingAlertService(analyzer);
        System.out.println("\nUnusual spending detection configured successfully!");
        
        // Review transactions that were already recorded.
        unusualSpendingAlertService.checkUnusualTransactions(account);
        input.pressEnterToContinue();
    }

    private void reviewUnusualTransaction() {
        
        System.out.println("\n===== REVIEW UNUSUAL TRANSACTIONS =====");
        List<Alert> reviewableAlerts = new ArrayList<>();
        
        // Collect unusual transaction alerts that still need attention.
        for (Alert alert : account.getAlerts()) {
            if (alert.getType() == AlertType.UNUSUAL_TRANSACTION
            && (alert.getReviewStatus() == ReviewStatus.PENDING
            || alert.getReviewStatus() == ReviewStatus.NOT_SURE)) {
                reviewableAlerts.add(alert);
            }
        }
        
        if (reviewableAlerts.isEmpty()) {
            System.out.println("No unusual transactions need review.");
            input.pressEnterToContinue();
            return;
        }
        
        // Display the transactions that need review.
        for (int i = 0; i < reviewableAlerts.size(); i++) {
            Alert alert = reviewableAlerts.get(i);
            Transaction transaction = alert.getRelatedTransaction();
            
            System.out.println("\n----------------------------");
            System.out.println((i + 1) + ". " + transaction.getDescription());
            System.out.println("Amount: " + transaction.getAmount());
            System.out.println("Category: " + transaction.getCategory().getName());
            System.out.println("Date: " + transaction.getDate());
            System.out.println("Review status: " + alert.getReviewStatus());
        }
        
        int choice = input.readIntInRange(
            "\nChoose a transaction to review (0 to return): ",
            0,
            reviewableAlerts.size()
        );
        
        if (choice == 0) {
            return;
        }
        
        Alert selectedAlert = reviewableAlerts.get(choice - 1);
        System.out.println("\n===== TRANSACTION REVIEW =====");
        System.out.println(selectedAlert.getMessage());
        System.out.println("\nDo you recognize this transaction?");
        System.out.println("1. Yes, I recognize it");
        System.out.println("2. No, I don't recognize it");
        System.out.println("3. I'm not sure");
        int decision = input.readIntInRange("Choose an option: ", 1, 3);
        
        switch (decision) {
            case 1:
                selectedAlert.confirmTransaction();
                System.out.println("Transaction marked as confirmed.");
                break;
            case 2:
                selectedAlert.markAsUnrecognized();
                System.out.println("Transaction marked as unrecognized.");
                break;
            case 3:
                selectedAlert.markAsNotSure();
                System.out.println("Transaction saved for later review.");
                break;
        }
        
        // The user has now opened and acted on this notification.
        selectedAlert.markAsRead();
        input.pressEnterToContinue();
    }

    //--------------------------------------------------------
    private void createFinancialGoal() {
        System.out.println("\n===== CREATE FINANCIAL GOAL =====");
        String description = input.readNonEmptyString(
            "Enter goal description: "
        );
        BigDecimal targetAmount = input.readAmount(
            "Enter target amount: ", false
        );
        BigDecimal savedAmount = input.readAmount(
            "Enter amount already saved (enter 0 if none): ", true
        );
        
        FinancialGoal goal = new FinancialGoal(
            description, targetAmount, savedAmount
        );
        
        account.addFinancialGoal(goal);
        
        System.out.println("\nFinancial goal created successfully!");
        System.out.println("Goal: " + goal.getDescription());
        System.out.println("Target amount: " + goal.getTargetAmount());
        System.out.println("Already saved: " + goal.getSavedAmount());
        System.out.println("Remaining amount: " + goal.getRemainingAmount());
        input.pressEnterToContinue();
    }

    private void viewFinancialGoals() {
        System.out.println("\n===== YOUR FINANCIAL GOALS =====");
        
        if (account.getFinancialGoals().isEmpty()) {
            System.out.println("You haven't created any financial goals yet.");
            input.pressEnterToContinue();
            return;
        }
        
        for (int i = 0; i < account.getFinancialGoals().size(); i++) {
            
            FinancialGoal goal = account.getFinancialGoals().get(i);
            
            System.out.println("\n----------------------------");
            System.out.println("Goal #" + (i + 1));
            System.out.println("Description: " + goal.getDescription());
            System.out.println("Target amount: " + goal.getTargetAmount());
            System.out.println("Amount saved: " + goal.getSavedAmount());
            System.out.println("Remaining amount: " + goal.getRemainingAmount());
            
            if (goal.isAchieved()) {
                System.out.println("Status: ACHIEVED!");
            } else {
                System.out.println("Status: In progress");
            }
        }
        
        System.out.println("\n----------------------------");
        input.pressEnterToContinue();
    }

    private void addSavingsToGoal() {
        
        System.out.println("\n===== ADD SAVINGS TO A GOAL =====");
        
        // Retrieve the user's existing goals.
        List<FinancialGoal> goals = account.getFinancialGoals();
        if (goals.isEmpty()) {
            System.out.println("You haven't created any financial goals yet.");
            input.pressEnterToContinue();
            return;
        }
        // Display available goals.
        for (int i = 0; i < goals.size(); i++) {
            FinancialGoal goal = goals.get(i);
            
            System.out.println(
                (i + 1) + ". " + goal.getDescription()
                + " (Remaining: " + goal.getRemainingAmount() + ")"
            );
        }
        
        System.out.println("0. Cancel");
        
        // Ask the user to select a goal.
        int choice = input.readIntInRange(
            "Select a goal: ", 0, goals.size()
        );
        
        if (choice == 0) {
            return;
        }
        
        // Retrieve the selected goal.
        FinancialGoal selectedGoal = goals.get(choice - 1);
        if (selectedGoal.isAchieved()) {
            System.out.println("This goal has already been achieved!");
            input.pressEnterToContinue();
            return;
        }
        
        // Ask how much the user has saved.
        BigDecimal amount = input.readAmount(
            "Enter the amount saved: ", false
        );

        selectedGoal.addSavings(amount);
        System.out.println("\nSavings added successfully!");
        System.out.println("Goal: " + selectedGoal.getDescription());
        System.out.println("Total saved: " + selectedGoal.getSavedAmount());
        System.out.println("Remaining amount: " + selectedGoal.getRemainingAmount());
        
        if (selectedGoal.isAchieved()) {
            System.out.println("Congratulations! You achieved your goal!");
        }
        input.pressEnterToContinue();
    }
    
    private void getSavingsSuggestions() {
        System.out.println("\n===== SAVINGS SUGGESTIONS =====");
        List<FinancialGoal> goals = account.getFinancialGoals();
        
        if (goals.isEmpty()) {
            System.out.println("You haven't created any financial goals yet.");
            input.pressEnterToContinue();
            return;
        }
        // Display available goals
        for (int i = 0; i < goals.size(); i++) {
            System.out.println(
                (i + 1) + ". " + goals.get(i).getDescription()
            );
        }
        
        System.out.println("0. Cancel");
        int choice = input.readIntInRange(
            "Select a goal: ", 0, goals.size()
        );
        
        if (choice == 0) {
            return;
        }
        
        FinancialGoal selectedGoal = goals.get(choice - 1);
        // Ask which month to analyze
        System.out.println("\nWhich month's spending should be analyzed?");
        int month = input.readIntInRange("Enter month (1-12): ", 1, 12);
        int year = input.readIntInRange("Enter year: ", 2000, 2100);
        YearMonth period = YearMonth.of(year, month);
        
        // Generate suggestions
        SavingsAdvisor advisor = new SavingsAdvisor();
        
        
        List<String> suggestions = advisor.generateSuggestions(
            selectedGoal,
            account.getBudgets(),
            account.getTransactions(),
            period
        );
        
        // Display suggestions
        System.out.println("\n===== YOUR SUGGESTIONS =====");
        for (String suggestion : suggestions) {
            System.out.println("- " + suggestion);
        }
        input.pressEnterToContinue();
    }

    
}

