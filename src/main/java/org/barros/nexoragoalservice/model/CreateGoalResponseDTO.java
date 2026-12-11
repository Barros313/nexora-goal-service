package org.barros.nexoragoalservice.model;

import java.math.BigDecimal;
import java.util.Objects;

public record CreateGoalResponseDTO(
    String goalId,
    BigDecimal targetAmount,
    BigDecimal savedAmount,
    BigDecimal remainingAmount,
    Double progressPercentage,
    String status
) {}
