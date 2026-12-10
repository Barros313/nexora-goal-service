package org.barros.nexoragoalservice.model;

import java.math.BigDecimal;
import java.util.Objects;

public class GoalDTO {

    private BigDecimal targetAmount;

    private BigDecimal savedAmount;

    private String status;

    public GoalDTO(BigDecimal targetAmount, BigDecimal savedAmount, String status) {
        this.targetAmount = targetAmount;
        this.savedAmount = savedAmount;
        this.status = status;
    }

    public GoalDTO() {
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

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    @Override
    public String toString() {
        return "GoalDTO{" +
                "targetAmount=" + targetAmount +
                ", savedAmount=" + savedAmount +
                ", status='" + status + '\'' +
                '}';
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        GoalDTO goalDTO = (GoalDTO) o;
        return Objects.equals(targetAmount, goalDTO.targetAmount) && Objects.equals(savedAmount, goalDTO.savedAmount) && Objects.equals(status, goalDTO.status);
    }

    @Override
    public int hashCode() {
        return Objects.hash(targetAmount, savedAmount, status);
    }
}
