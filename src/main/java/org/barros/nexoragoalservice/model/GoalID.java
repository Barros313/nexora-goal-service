package org.barros.nexoragoalservice.model;

public class GoalID {

    private String id;

    public GoalID(String id) {
        this.id = id;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public static GoalID toGoalID(String goalID) {
        if (goalID.trim().isEmpty()) {
            throw new IllegalArgumentException("Empty goalID");
        }
        return new GoalID(goalID);
    }
}
