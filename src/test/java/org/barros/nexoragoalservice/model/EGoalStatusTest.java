package org.barros.nexoragoalservice.model;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class EGoalStatusTest {

    static EGoalStatus expectedAchieved = EGoalStatus.ACHIEVED;
    static EGoalStatus expectedInProgress = EGoalStatus.IN_PROGRESS;
    static EGoalStatus expectedCancelled = EGoalStatus.CANCELLED;

    @Test
    void hasToAcceptUpperCaseInput() {
        EGoalStatus achievedUpperCaseInput = EGoalStatus.toEGoalStatus("ACHIEVED");
        EGoalStatus inProgressUpperCaseInput = EGoalStatus.toEGoalStatus("IN_PROGRESS");
        EGoalStatus cancelledUpperCaseInput = EGoalStatus.toEGoalStatus("CANCELLED");

        assertEquals(expectedAchieved, achievedUpperCaseInput);
        assertEquals(expectedInProgress, inProgressUpperCaseInput);
        assertEquals(expectedCancelled, cancelledUpperCaseInput);
    }

    @Test
    void hasToAcceptLowerCaseInput() {
        EGoalStatus achievedLowerCaseInput = EGoalStatus.toEGoalStatus("achieved");
        EGoalStatus inProgressLowerCaseInput = EGoalStatus.toEGoalStatus("in_progress");
        EGoalStatus cancelledLowerCaseInput = EGoalStatus.toEGoalStatus("cancelled");

        assertEquals(expectedAchieved, achievedLowerCaseInput);
        assertEquals(expectedInProgress, inProgressLowerCaseInput);
        assertEquals(expectedCancelled, cancelledLowerCaseInput);
    }

    @Test
    void hasToAcceptCapitalLetterInput() {
        EGoalStatus achievedUpperFirstLetterInput = EGoalStatus.toEGoalStatus("Achieved");
        EGoalStatus inProgressUpperFirstLetterInput = EGoalStatus.toEGoalStatus("In_Progress");
        EGoalStatus cancelledUpperFirstLetterInput = EGoalStatus.toEGoalStatus("Cancelled");

        assertEquals(expectedAchieved, achievedUpperFirstLetterInput);
        assertEquals(expectedInProgress, inProgressUpperFirstLetterInput);
        assertEquals(expectedCancelled, cancelledUpperFirstLetterInput);
    }

    @Test
    void hasToAcceptIntercalatingLetterCaseInput() {
        EGoalStatus achievedIntercalatingCaseInput = EGoalStatus.toEGoalStatus("aChIeVeD");
        EGoalStatus inProgressIntercalatingCaseInput = EGoalStatus.toEGoalStatus("iN_pRoGrEsS");
        EGoalStatus cancelledIntercalatingCaseInput = EGoalStatus.toEGoalStatus("cAnCeLlEd");

        assertEquals(expectedAchieved, achievedIntercalatingCaseInput);
        assertEquals(expectedInProgress, inProgressIntercalatingCaseInput);
        assertEquals(expectedCancelled, cancelledIntercalatingCaseInput);
    }

    @Test
    void hasToAcceptTrailingCharactersInInput() {
        EGoalStatus achievedLeftPadding = EGoalStatus.toEGoalStatus("   achieved");
        EGoalStatus inProgressRightPadding = EGoalStatus.toEGoalStatus("in_progress   ");
        EGoalStatus cancelledPadding = EGoalStatus.toEGoalStatus("   cancelled   ");

        assertEquals(expectedAchieved, achievedLeftPadding);
        assertEquals(expectedInProgress, inProgressRightPadding);
        assertEquals(expectedCancelled, cancelledPadding);
    }

    @Test
    void hasToThrowIllegalArgumentExceptionWhenInvalidArgument() {
        String invalidStatus = "invalidStatusText";
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
           EGoalStatus.toEGoalStatus(invalidStatus);
        });

        String exceptedMessage = "Invalid status: " + invalidStatus;
        String actualMessage = exception.getMessage();

        assertTrue(actualMessage.contains(exceptedMessage));
    }
}