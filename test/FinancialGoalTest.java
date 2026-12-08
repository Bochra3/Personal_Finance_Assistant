package test;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.math.BigDecimal;
import model.FinancialGoal;

public class FinancialGoalTest {

    @Test
    void shouldHandleSavedAmountGreaterThanTarget() {

        FinancialGoal goal = new FinancialGoal(
            "Laptop",
            new BigDecimal("1000.00"),
            new BigDecimal("1200.00")
        );

        assertTrue(goal.isAchieved());

        assertEquals(
            BigDecimal.ZERO,
            goal.getRemainingAmount()
        );
    }

    @Test
    void shouldRecognizeGoalAsAchievedWhenSavedAmountEqualsTarget() {
        
        FinancialGoal goal = new FinancialGoal(
            "Laptop",
            new BigDecimal("1000.00"),
            new BigDecimal("1000.00")
        );
        
        assertTrue(goal.isAchieved());
        assertEquals(
            0,
            goal.getRemainingAmount().compareTo(BigDecimal.ZERO)
        );
    }
}

