package org.barros.nexoragoalservice.model;

public enum EGoalStatus {
    ACHIEVED,
    IN_PROGRESS,
    CANCELLED;

    public static EGoalStatus toEGoalStatus(String status) {
        return switch (status.trim().toLowerCase()) {
            case "achieved" -> ACHIEVED;
            case "in_progress" -> IN_PROGRESS;
            case "cancelled" -> CANCELLED;
            default -> throw new IllegalArgumentException("Invalid status: " + status);
        };
    }
}