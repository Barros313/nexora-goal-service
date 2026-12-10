package org.barros.nexoragoalservice.service;

import org.barros.nexoragoalservice.model.*;
import org.barros.nexoragoalservice.repository.GoalRepository;
import org.springframework.stereotype.Service;
import org.barros.mongodb_sequence_generator.service.IdGeneratorService;

import java.util.List;


@Service
public class GoalService {

    private final GoalRepository goalRepository;
    private final IdGeneratorService idGeneratorService;

    public GoalService(GoalRepository goalRepository, IdGeneratorService idGeneratorService) {
        this.goalRepository = goalRepository;
        this.idGeneratorService = idGeneratorService;
    }

    public List<GoalDTO> getAllGoals() {
        List<Goal> goals = this.goalRepository.findAll();

        return List.of();
    }

    public CreateGoalResponseDTO createGoal(GoalDTO goalDTO) {
        EGoalStatus status = EGoalStatus.toEGoalStatus(goalDTO.getStatus());
        GoalID goalID = generateGoalId();

        Goal goal = status != null ?
                GoalMapper.toGoal(goalDTO, goalID, status)
                : GoalMapper.toGoal(goalDTO, goalID);

        assert goal != null;
        this.goalRepository.save(goal);

        return null;
    }

    private GoalID generateGoalId() {
        return GoalID.toGoalID(
                idGeneratorService.generateId("goal")
        );
    }
}
