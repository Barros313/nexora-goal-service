package org.barros.nexoragoalservice.model;

import java.math.BigDecimal;

public class RemainingAmount extends GoalAmount {

    public RemainingAmount(BigDecimal remaining, BigDecimal target, BigDecimal saved) {
        super(validate(remaining, target, saved));
    }

    private static BigDecimal validate(BigDecimal remaining, BigDecimal target, BigDecimal saved) {
        BigDecimal remainingPlusSaved = remaining.add(saved);

        if (remaining.compareTo(target) > 0 || remainingPlusSaved.compareTo(target) != 0) {
            throw new IllegalArgumentException("Remaining amount incompatible with target and/or saved amount");
        }

        return remaining;
    }
}
