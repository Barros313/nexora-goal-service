package org.barros.nexoragoalservice.controller;

import org.barros.nexoragoalservice.model.CreateGoalResponseDTO;
import org.barros.nexoragoalservice.model.GoalDTO;
import org.barros.nexoragoalservice.service.GoalService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/goals")
public class GoalController {

    private final GoalService goalService;

    public GoalController(GoalService goalService) {
        this.goalService = goalService;
    }


    @GetMapping()
    public ResponseEntity<List<GoalDTO>> getGoals() {
        return ResponseEntity.ok(this.goalService.getAllGoals());
    }

    @PostMapping
    public ResponseEntity<CreateGoalResponseDTO> createGoal(GoalDTO goalDTO) {
        CreateGoalResponseDTO createGoalResponseDTO = this.goalService.createGoal(goalDTO);

        URI location = URI.create("/goal/" + createGoalResponseDTO.getGoalId());

        return ResponseEntity.created(location).body(createGoalResponseDTO);
    }
}
