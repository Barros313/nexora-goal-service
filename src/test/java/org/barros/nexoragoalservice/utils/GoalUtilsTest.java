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

    /* FIXME: Refactor target amount to not permit zero or negative value
     *
     * Remove this test after
     */
    @Test
    void getProcessPercentage_withTargetAmountEqualsZero_throwException() {
        Exception exception = assertThrows(ArithmeticException.class, () ->
            GoalUtils.getProgressPercentage(targetEqualsZero())
        );

        String expectedMessage = "Cannot divide by zero";
        String actualMessage = exception.getMessage();

        assertEquals(expectedMessage, actualMessage);
    }

    @Test
    void getProgressPercentage_withSavedAmountLessThanTargetAmount_returnsPositiveNumber() {
        Double progress = GoalUtils.getProgressPercentage(savedLessThanTarget());

        assertEquals(30, progress);
    }

    @Test
    void getProgressPercentage_withSavedAmountEqualsTargetAmount_returnsOneHundred() {
        Double progress = GoalUtils.getProgressPercentage(savedEqualsTarget());

        assertEquals(100, progress);
    }

    @Test
    void getProgressPercentage_withSavedAmountMoreThanTargetAmount_returnsOneHundred() {
        Double progress = GoalUtils.getProgressPercentage(savedMoreThanTarget());

        assertEquals(100, progress);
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

    private static Goal targetEqualsZero() {
        return new Goal.builder(GoalID.toGoalID("4-1234567891234"), BigDecimal.ZERO)
                .savedAmount(BigDecimal.valueOf(50))
                .build();
    }
}