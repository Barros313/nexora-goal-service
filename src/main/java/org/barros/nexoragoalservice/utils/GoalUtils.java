package org.barros.nexoragoalservice.utils;

import org.barros.nexoragoalservice.model.Goal;
import org.barros.nexoragoalservice.model.TargetAmount;

import java.math.BigDecimal;
import java.math.RoundingMode;

public final class GoalUtils {


    public static BigDecimal getGoalRemainingAmount(Goal goal) {
        BigDecimal difference = goal.getTargetAmount().getValue().subtract(goal.getSavedAmount().getValue());

        return difference.compareTo(BigDecimal.ZERO) > 0
                ? difference
                : BigDecimal.ZERO;
    }

    public static Double getProgressPercentage(Goal goal) {
        BigDecimal saved = goal.getSavedAmount().getValue();
        TargetAmount target = goal.getTargetAmount();

        if (target.getValue().compareTo(BigDecimal.ZERO) == 0) {
            throw new ArithmeticException("Cannot divide by zero");
        }

        BigDecimal progress = saved
                .divide(target.getValue(), 4, RoundingMode.HALF_UP)
                .multiply(BigDecimal.valueOf(100));

        return progress.compareTo(BigDecimal.valueOf(100)) < 0
                ? progress.doubleValue()
                : 100;
    }
}
