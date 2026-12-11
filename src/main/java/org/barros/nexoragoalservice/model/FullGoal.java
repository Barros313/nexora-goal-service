package org.barros.nexoragoalservice.model;

import java.math.BigDecimal;
import java.util.Objects;

public class FullGoal {

    private GoalID goalId;

    private TargetAmount targetAmount;

    private SavedAmount savedAmount;

    private RemainingAmount remainingAmount;

    private ProgressPercentage progressPercentage;

    private EGoalStatus status;

    public FullGoal(GoalID goalId, TargetAmount targetAmount, SavedAmount savedAmount, RemainingAmount remainingAmount, ProgressPercentage progressPercentage, EGoalStatus status) {
        this.goalId = goalId;
        this.targetAmount = targetAmount;
        this.savedAmount = savedAmount;
        this.remainingAmount = remainingAmount;
        this.progressPercentage = progressPercentage;
        this.status = status;
    }

    public GoalID getGoalId() {
        return goalId;
    }

    public void setGoalId(GoalID goalId) {
        this.goalId = goalId;
    }

    public TargetAmount getTargetAmount() {
        return targetAmount;
    }

    public void setTargetAmount(TargetAmount targetAmount) {
        this.targetAmount = targetAmount;
    }

    public SavedAmount getSavedAmount() {
        return savedAmount;
    }

    public void setSavedAmount(SavedAmount savedAmount) {
        this.savedAmount = savedAmount;
    }

    public RemainingAmount getRemainingAmount() {
        return remainingAmount;
    }

    public void setRemainingAmount(RemainingAmount remainingAmount) {
        this.remainingAmount = remainingAmount;
    }

    public ProgressPercentage getProgressPercentage() {
        return progressPercentage;
    }

    public void setProgressPercentage(ProgressPercentage progressPercentage) {
        this.progressPercentage = progressPercentage;
    }

    public EGoalStatus getStatus() {
        return status;
    }

    public void setStatus(EGoalStatus status) {
        this.status = status;
    }

    @Override
    public String toString() {
        return "FullGoal{" +
                "goalId=" + goalId +
                ", targetAmount=" + targetAmount +
                ", savedAmount=" + savedAmount +
                ", remainingAmount=" + remainingAmount +
                ", progressPercentage=" + progressPercentage +
                ", status=" + status +
                '}';
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        FullGoal fullGoal = (FullGoal) o;
        return Objects.equals(goalId, fullGoal.goalId) && Objects.equals(targetAmount, fullGoal.targetAmount) && Objects.equals(savedAmount, fullGoal.savedAmount) && Objects.equals(remainingAmount, fullGoal.remainingAmount) && Objects.equals(progressPercentage, fullGoal.progressPercentage) && status == fullGoal.status;
    }

    @Override
    public int hashCode() {
        return Objects.hash(goalId, targetAmount, savedAmount, remainingAmount, progressPercentage, status);
    }
}
