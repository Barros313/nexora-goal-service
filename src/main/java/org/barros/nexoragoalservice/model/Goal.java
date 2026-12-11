package org.barros.nexoragoalservice.model;

import org.springframework.data.mongodb.core.mapping.Document;

import java.math.BigDecimal;
import java.util.Objects;

@Document(collection = "goals")
public class Goal {

    private final GoalID goalId;

    private final TargetAmount targetAmount;

    private final SavedAmount savedAmount;

    private final EGoalStatus status;

    private Goal(builder builder) {
        this.goalId = builder.goalId;
        this.targetAmount = builder.targetAmount;
        this.savedAmount = builder.savedAmount;
        this.status = builder.status;
    }

    public GoalID getGoalId() {
        return goalId;
    }

    public TargetAmount getTargetAmount() {
        return targetAmount;
    }

    public SavedAmount getSavedAmount() {
        return savedAmount;
    }

    public EGoalStatus getStatus() {
        return status;
    }

    private static TargetAmount toTargetAmount(BigDecimal value) {
        return new TargetAmount(value);
    }

    private static SavedAmount toSavedAmount(BigDecimal value) {
        return new SavedAmount(value);
    }

    public static class builder {
        private final GoalID goalId;
        private final TargetAmount targetAmount;
        private SavedAmount savedAmount;
        private EGoalStatus status;

        public builder(GoalID goalId, BigDecimal targetAmount) {
            this.goalId = goalId;
            this.targetAmount = toTargetAmount(targetAmount);
        }

        public builder savedAmount(BigDecimal savedAmount) {
            this.savedAmount = toSavedAmount(
                    Objects.requireNonNullElseGet(savedAmount, () -> BigDecimal.valueOf(0))
            );
            return this;
        }

        public builder status(EGoalStatus status) {
            this.status = Objects.requireNonNullElse(status, EGoalStatus.IN_PROGRESS);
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
        return Objects.equals(goalId, goal.goalId) && Objects.equals(targetAmount, goal.targetAmount) && Objects.equals(savedAmount, goal.savedAmount) && status == goal.status;
    }

    @Override
    public int hashCode() {
        return Objects.hash(goalId, targetAmount, savedAmount, status);
    }

    @Override
    public String toString() {
        return "Goal{" +
                "goalId=" + goalId +
                ", targetAmount=" + targetAmount +
                ", savedAmount=" + savedAmount +
                ", status=" + status +
                '}';
    }
}
