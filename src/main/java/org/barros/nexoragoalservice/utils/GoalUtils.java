package org.barros.nexoragoalservice.utils;

import org.barros.nexoragoalservice.model.Goal;

import java.math.BigDecimal;

public final class GoalUtils {


    public static BigDecimal getGoalRemainingAmount(Goal goal) {
        BigDecimal difference = goal.getTargetAmount().subtract(goal.getSavedAmount());

        return difference.compareTo(BigDecimal.ZERO) > 0
                ? difference
                : BigDecimal.ZERO;
    }

}
