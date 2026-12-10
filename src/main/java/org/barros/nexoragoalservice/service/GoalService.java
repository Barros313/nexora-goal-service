package org.barros.nexoragoalservice.service;

import org.barros.nexoragoalservice.model.Goal;
import org.barros.nexoragoalservice.model.GoalDTO;
import org.barros.nexoragoalservice.repository.GoalRepository;
import org.springframework.stereotype.Service;

import java.util.List;


@Service
public class GoalService {

    private final GoalRepository goalRepository;

    public GoalService(GoalRepository goalRepository) {
        this.goalRepository = goalRepository;
    }

    public List<GoalDTO> getAllGoals() {
        List<Goal> goals = this.goalRepository.findAll();

        return List.of();
    }

    }
}
