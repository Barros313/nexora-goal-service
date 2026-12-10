package org.barros.nexoragoalservice.model;

import java.math.BigDecimal;

public class GoalDTO {

    private String goalId;

    private BigDecimal targetAmount;

    private BigDecimal savedAmount;

    private BigDecimal remainingAmount;

    private Long progressPercentage;

    private String status;
}
