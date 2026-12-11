package org.barros.nexoragoalservice.model;

import java.math.BigDecimal;

public class SavedAmount extends GoalAmount {

    public SavedAmount(BigDecimal saved, BigDecimal target, BigDecimal remaining) {
        super(validate(saved, target, remaining));
    }

    public SavedAmount(BigDecimal value) {
        super(value);
    }

    private static BigDecimal validate(BigDecimal saved, BigDecimal target, BigDecimal remaining) {
        BigDecimal savedPlusRemaining = saved.add(remaining);

        if (savedPlusRemaining.compareTo(target) != 0) {
            throw new IllegalArgumentException("Saved amount incompatible with target and/or remaining amount");
        }

        return saved;
    }
}
