package org.barros.nexoragoalservice.model;

import java.math.BigDecimal;
import java.util.Objects;

public class Goal {

    private GoalID goalId;

    private BigDecimal targetAmount;

    private BigDecimal savedAmount;

    private BigDecimal remainingAmount;

    private Long progressPercentage;

    private EGoalStatus status;

    private Goal(builder builder) {
        this.goalId = builder.goalId;
        this.targetAmount = builder.targetAmount;
        this.savedAmount = builder.savedAmount;
        this.remainingAmount = builder.remainingAmount;
        this.progressPercentage = builder.progressPercentage;
        this.status = builder.status;
    }

    public GoalID getGoalId() {
        return goalId;
    }

    public BigDecimal getTargetAmount() {
        return targetAmount;
    }

    public BigDecimal getSavedAmount() {
        return savedAmount;
    }

    public BigDecimal getRemainingAmount() {
        return remainingAmount;
    }

    public Long getProgressPercentage() {
        return progressPercentage;
    }

    public EGoalStatus getStatus() {
        return status;
    }

    public static class builder {
        private GoalID goalId;
        private BigDecimal targetAmount;
        private BigDecimal savedAmount;
        private BigDecimal remainingAmount;
        private Long progressPercentage;
        private EGoalStatus status;

        public builder(String goalId, BigDecimal targetAmount) {
            this.goalId = GoalID.toGoalID(goalId);
            this.targetAmount = targetAmount;
        }

        public builder savedAmount(BigDecimal savedAmount) {
            this.savedAmount = Objects.requireNonNullElseGet(savedAmount, () -> BigDecimal.valueOf(0));
            return this;
        }

        public builder remainingAmount(BigDecimal remainingAmount) {
            this.remainingAmount = Objects.requireNonNullElseGet(remainingAmount, () -> BigDecimal.valueOf(0));
            return this;
        }

        public builder progressPercentage(Long progressPercentage) {
            this.progressPercentage = Objects.requireNonNullElse(progressPercentage, 0L);
            return this;
        }

        public builder status(String status) {
            this.status = (status == null || status.trim().isEmpty())
                    ? EGoalStatus.IN_PROGRESS
                    : EGoalStatus.toEGoalStatus(status);
            return this;
        }

        public Goal build() {
            return new Goal(this);
        }
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Goal goal = (Goal) o;
        return Objects.equals(goalId, goal.goalId) && Objects.equals(targetAmount, goal.targetAmount) && Objects.equals(savedAmount, goal.savedAmount) && Objects.equals(remainingAmount, goal.remainingAmount) && Objects.equals(progressPercentage, goal.progressPercentage) && status == goal.status;
    }

    @Override
    public int hashCode() {
        return Objects.hash(goalId, targetAmount, savedAmount, remainingAmount, progressPercentage, status);
    }

    @Override
    public String toString() {
        return "Goal{" +
                "goalId=" + goalId +
                ", targetAmount=" + targetAmount +
                ", savedAmount=" + savedAmount +
                ", remainingAmount=" + remainingAmount +
                ", progressPercentage=" + progressPercentage +
                ", status=" + status +
                '}';
    }
}
