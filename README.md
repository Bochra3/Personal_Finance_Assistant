
# Personal Finance and Budgeting Application

A Java console application that helps users manage their personal finances by tracking income and expenses, categorizing transactions, setting monthly budgets, detecting unusual spending, managing savings goals, and generating savings suggestions.

Created as the final project for our **Object-Oriented Programming course** in December 2026.

## Overview

The application provides a simple way to organize financial activities and monitor spending. Users can record transactions, create monthly budgets, track savings goals, and receive alerts when spending limits are exceeded or unusual expenses are detected.

It uses transparent, rule-based analysis to provide spending insights and suggestions rather than machine learning.

## Features

- **Account Management:** Create an account with an initial balance and track the current balance.
- **Transaction Management:** Record income and expenses and view transaction history.
- **Transaction Categorization:** Categorize expenses automatically using keywords or manually.
- **Budget Management:** Create monthly budgets by category and monitor spending, remaining amounts, and budget status.
- **Budget Alerts:** Receive notifications when a budget limit is exceeded.
- **Unusual Spending Detection:** Identify unusual expenses using configurable threshold-based or category-based analysis.
- **Alert Management:** View notifications and review unusual transactions.
- **Savings Goals:** Create financial goals, track progress, and add savings contributions.
- **Savings Suggestions:** Receive recommendations based on financial goals and monthly budget usage.

## Object-Oriented Design

The application was designed using several Object-Oriented Programming principles:

- **Encapsulation:** Protecting internal data through private attributes, controlled access, and validation.
- **Abstraction:** Defining common behaviors through interfaces.
- **Polymorphism:** Using different implementations of the same interface.
- **Composition:** Using the `Account` class to manage transactions, budgets, financial goals, and alerts.
- **Strategy Design Pattern:** Allowing different transaction categorization and spending analysis approaches to be used interchangeably.

### Strategy Implementations

| Interface | Implementations |
|---|---|
| `TransactionCategorizationStrategy` | `KeywordCategorization`, `ManualCategorization` |
| `SpendingAnalysisStrategy` | `ThresholdAnalysis`, `CategoryAnalysis` |

The application uses `BigDecimal` for monetary calculations to avoid floating-point precision problems.

## Project Structure

```text
Personal_Finance_Assistant/
│
├── src/
│   ├── model/
│   ├── service/
│   ├── strategy/
│   └── console/
│
├── test/
│
├── lib/
│   └── junit-platform-console-standalone-1.14.3.jar
│
├── docs/
│   ├── Report.pdf
│   └── presentation.pdf
│
├── UML diagram/
│
├── .gitignore
└── README.md
```

## Demonstration Scenarios

The application demonstrates three main scenarios:

**1. Transaction Management and Budget Monitoring**
- Record income and expenses.
- Create a monthly Food budget of 300 TND.
- Automatically categorize expenses.
- Detect when total spending reaches 320 TND and generate a budget alert.

**2. Unusual Spending Detection**
- Configure category-based analysis.
- Review unusual transactions.
- Switch to threshold-based analysis to detect expenses exceeding a specified amount.

**3. Savings Goals and Recommendations**
- Create a savings goal with a target amount.
- Add savings contributions and track progress.
- Generate suggestions based on the goal and monthly budget usage.

## Testing

The application was tested using **JUnit 5**.

- 71 test cases
- 13 test classes
- 71 successful tests
- 0 failed tests

The tests cover financial calculations, data validation, transaction categorization, budget monitoring, unusual spending detection, and savings recommendations.

## Technologies Used

- **Java** – Application development
- **JUnit 5** – Unit testing
- **Visual Studio Code** – Development environment
- **Object-Oriented Programming** – Application design

## Limitations and Future Improvements

Some possible improvements include:

- Integrating a database for persistent data storage.
- Supporting multiple user accounts.
- Developing a graphical user interface.
- Improving automatic transaction categorization.
- Introducing more advanced spending analysis and personalized recommendations.
- Integrating Maven for build and dependency management.

## Documentation

The repository includes the technical project report, presentation, and UML class diagram for further details about the application's design and implementation.
