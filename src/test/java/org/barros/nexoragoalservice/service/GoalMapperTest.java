package org.barros.nexoragoalservice.service;

import org.barros.nexoragoalservice.model.EGoalStatus;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class GoalMapperTest {

    @Test
    void toEGoalStatus_withUpperCaseInput_returnsSuccess() {
        EGoalStatus achievedUpperCaseInput = GoalMapper.toEGoalStatus("ACHIEVED");
        EGoalStatus inProgressUpperCaseInput = GoalMapper.toEGoalStatus("IN_PROGRESS");
        EGoalStatus cancelledUpperCaseInput = GoalMapper.toEGoalStatus("CANCELLED");

        assertEquals(expectedAchieved(), achievedUpperCaseInput);
        assertEquals(expectedInProgress(), inProgressUpperCaseInput);
        assertEquals(expectedCancelled(), cancelledUpperCaseInput);
    }

    @Test
    void toEGoalStatus_withLowerCaseInput_returnsSuccess() {
        EGoalStatus achievedLowerCaseInput = GoalMapper.toEGoalStatus("achieved");
        EGoalStatus inProgressLowerCaseInput = GoalMapper.toEGoalStatus("in_progress");
        EGoalStatus cancelledLowerCaseInput = GoalMapper.toEGoalStatus("cancelled");

        assertEquals(expectedAchieved(), achievedLowerCaseInput);
        assertEquals(expectedInProgress(), inProgressLowerCaseInput);
        assertEquals(expectedCancelled(), cancelledLowerCaseInput);
    }

    @Test
    void toEGoalStatus_withUpperCaseFirstLatterInput_returnsSuccess() {
        EGoalStatus achievedUpperFirstLetterInput = GoalMapper.toEGoalStatus("Achieved");
        EGoalStatus inProgressUpperFirstLetterInput = GoalMapper.toEGoalStatus("In_Progress");
        EGoalStatus cancelledUpperFirstLetterInput = GoalMapper.toEGoalStatus("Cancelled");

        assertEquals(expectedAchieved(), achievedUpperFirstLetterInput);
        assertEquals(expectedInProgress(), inProgressUpperFirstLetterInput);
        assertEquals(expectedCancelled(), cancelledUpperFirstLetterInput);
    }

    @Test
    void toEGoalStatus_withIntercalatingLetterCaseInput_returnsSuccess() {
        EGoalStatus achievedIntercalatingCaseInput = GoalMapper.toEGoalStatus("aChIeVeD");
        EGoalStatus inProgressIntercalatingCaseInput = GoalMapper.toEGoalStatus("iN_pRoGrEsS");
        EGoalStatus cancelledIntercalatingCaseInput = GoalMapper.toEGoalStatus("cAnCeLlEd");

        assertEquals(expectedAchieved(), achievedIntercalatingCaseInput);
        assertEquals(expectedInProgress(), inProgressIntercalatingCaseInput);
        assertEquals(expectedCancelled(), cancelledIntercalatingCaseInput);
    }

    @Test
    void toEGoalStatus_withLeftRightPadding_returnsSuccess() {
        EGoalStatus achievedLeftPadding = GoalMapper.toEGoalStatus("   achieved");
        EGoalStatus inProgressRightPadding = GoalMapper.toEGoalStatus("in_progress   ");
        EGoalStatus cancelledPadding = GoalMapper.toEGoalStatus("   cancelled   ");

        assertEquals(expectedAchieved(), achievedLeftPadding);
        assertEquals(expectedInProgress(), inProgressRightPadding);
        assertEquals(expectedCancelled(), cancelledPadding);
    }

    @Test
    void toEGoalStatus_withInvalidInput_throwIllegalArgumentException() {
        String invalidStatus = "invalidStatusText";
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            GoalMapper.toEGoalStatus(invalidStatus);
        });

        String exceptedMessage = "Invalid status: " + invalidStatus;
        String actualMessage = exception.getMessage();

        assertTrue(actualMessage.contains(exceptedMessage));
    }

    private static EGoalStatus expectedAchieved() {
        return EGoalStatus.ACHIEVED;
    }

    private static EGoalStatus expectedInProgress() {
            return EGoalStatus.IN_PROGRESS;
    }

    private static EGoalStatus expectedCancelled() {
        return EGoalStatus.CANCELLED;
    }
}