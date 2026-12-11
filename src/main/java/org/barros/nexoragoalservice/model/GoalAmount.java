package org.barros.nexoragoalservice.model;

import java.math.BigDecimal;
import java.util.Objects;

public abstract class GoalAmount {

    private final BigDecimal value;

    public GoalAmount(BigDecimal value) {
        this.value = this.validateValue(value);
    }

    private BigDecimal validateValue(BigDecimal value) {
        if (value == null) {
            throw new IllegalArgumentException("Amount cannot be null");
        }

        if (value.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("Amount value cannot be less than zero. Value: " + value);
        }

        return value;
    }

    public BigDecimal getValue() {
        return value;
    }
}
