package org.barros.nexoragoalservice.utils;

import org.barros.nexoragoalservice.model.Goal;
import org.barros.nexoragoalservice.model.GoalID;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.*;

class GoalUtilsTest {

    @Test
    void getGoalRemainingAmount_withSavedAmountLessThanTargetAmount_returnsPositiveNumber() {
        BigDecimal remaining = GoalUtils.getGoalRemainingAmount(savedLessThanTarget());

        assertTrue(remaining.compareTo(BigDecimal.ZERO) > 0);
        assertEquals(remaining, BigDecimal.valueOf(700));
    }

    @Test
    void getGoalRemainingAmount_withSavedAmountEqualsTargetAmount_returnsZero() {
        BigDecimal remaining = GoalUtils.getGoalRemainingAmount(savedEqualsTarget());

        assertEquals(0, remaining.compareTo(BigDecimal.ZERO));
    }

    @Test
    void getGoalRemainingAmount_withSavedAmountMoreThanTargetAmount_returnsZero() {
        BigDecimal remaining = GoalUtils.getGoalRemainingAmount(savedMoreThanTarget());

        assertEquals(0, remaining.compareTo(BigDecimal.ZERO));
    }

    private static Goal savedLessThanTarget() {
        return new Goal.builder(GoalID.toGoalID("1-1234567891234"), BigDecimal.valueOf(1000))
                .savedAmount(BigDecimal.valueOf(300))
                .build();
    }

    private static Goal savedEqualsTarget() {
        return new Goal.builder(GoalID.toGoalID("2-1234567891234"), BigDecimal.valueOf(500))
                .savedAmount(BigDecimal.valueOf(500))
                .build();
    }

    private static Goal savedMoreThanTarget() {
        return new Goal.builder(GoalID.toGoalID("3-1234567891234"), BigDecimal.valueOf(300))
                .savedAmount(BigDecimal.valueOf(700))
                .build();
    }
}