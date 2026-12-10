package org.barros.nexoragoalservice.model;

import java.math.BigDecimal;
import java.util.Objects;

public class CreateGoalResponseDTO {

    private String goalId;

    private BigDecimal targetAmount;

    private BigDecimal savedAmount;

    private BigDecimal remainingAmount;

    private Double progressPercentage;

    private String status;

    public CreateGoalResponseDTO(String goalId, BigDecimal targetAmount, BigDecimal savedAmount, BigDecimal remainingAmount, Double progressPercentage, String status) {
        this.goalId = goalId;
        this.targetAmount = targetAmount;
        this.savedAmount = savedAmount;
        this.remainingAmount = remainingAmount;
        this.progressPercentage = progressPercentage;
        this.status = status;
    }

    public CreateGoalResponseDTO() {
    }

    public String getGoalId() {
        return goalId;
    }

    public void setGoalId(String goalId) {
        this.goalId = goalId;
    }

    public BigDecimal getTargetAmount() {
        return targetAmount;
    }

    public void setTargetAmount(BigDecimal targetAmount) {
        this.targetAmount = targetAmount;
    }

    public BigDecimal getSavedAmount() {
        return savedAmount;
    }

    public void setSavedAmount(BigDecimal savedAmount) {
        this.savedAmount = savedAmount;
    }

    public BigDecimal getRemainingAmount() {
        return remainingAmount;
    }

    public void setRemainingAmount(BigDecimal remainingAmount) {
        this.remainingAmount = remainingAmount;
    }

    public Double getProgressPercentage() {
        return progressPercentage;
    }

    public void setProgressPercentage(Double progressPercentage) {
        this.progressPercentage = progressPercentage;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    @Override
    public String toString() {
        return "CreateGoalResponseDTO{" +
                "goalId='" + goalId + '\'' +
                ", targetAmount=" + targetAmount +
                ", savedAmount=" + savedAmount +
                ", remainingAmount=" + remainingAmount +
                ", progressPercentage=" + progressPercentage +
                ", status='" + status + '\'' +
                '}';
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        CreateGoalResponseDTO that = (CreateGoalResponseDTO) o;
        return Objects.equals(goalId, that.goalId) && Objects.equals(targetAmount, that.targetAmount) && Objects.equals(savedAmount, that.savedAmount) && Objects.equals(remainingAmount, that.remainingAmount) && Objects.equals(progressPercentage, that.progressPercentage) && Objects.equals(status, that.status);
    }

    @Override
    public int hashCode() {
        return Objects.hash(goalId, targetAmount, savedAmount, remainingAmount, progressPercentage, status);
    }
}
