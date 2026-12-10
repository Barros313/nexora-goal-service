package org.barros.nexoragoalservice.service;

import org.barros.nexoragoalservice.model.EGoalStatus;
import org.barros.nexoragoalservice.model.Goal;
import org.barros.nexoragoalservice.model.GoalDTO;
import org.barros.nexoragoalservice.model.GoalID;

import static org.barros.nexoragoalservice.model.EGoalStatus.*;


public final class GoalMapper {

    private GoalMapper() {
        throw new UnsupportedOperationException("Utility class: " + this.getClass().getName());
    }

    public static Goal toGoal(GoalDTO goalDTO, GoalID goalID) {
        if (goalDTO == null || goalID == null) {
            return null;
        }

        return new Goal.builder(goalID, goalDTO.getTargetAmount())
                .savedAmount(goalDTO.getSavedAmount())
                .build();
    }

    public static Goal toGoal(GoalDTO goalDTO, GoalID goalID, EGoalStatus goalStatus) {
        if (goalDTO == null || goalID == null || goalStatus == null) {
            return null;
        }

        return new Goal.builder(goalID, goalDTO.getTargetAmount())
                .savedAmount(goalDTO.getSavedAmount())
                .status(goalStatus)
                .build();
    }

    public static EGoalStatus toEGoalStatus(String status) {
        return switch (status.trim().toLowerCase()) {
            case "achieved" -> ACHIEVED;
            case "in_progress" -> IN_PROGRESS;
            case "cancelled" -> CANCELLED;
            default -> throw new IllegalArgumentException("Invalid status: " + status);
        };
    }
}
