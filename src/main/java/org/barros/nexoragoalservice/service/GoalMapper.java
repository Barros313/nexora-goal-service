package org.barros.nexoragoalservice.service;

import org.barros.nexoragoalservice.model.EGoalStatus;
import org.barros.nexoragoalservice.model.Goal;
import org.barros.nexoragoalservice.model.GoalDTO;
import org.barros.nexoragoalservice.model.GoalID;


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
}
