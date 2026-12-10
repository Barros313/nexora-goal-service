package org.barros.nexoragoalservice.repository;

import org.barros.nexoragoalservice.model.Goal;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface GoalRepository extends MongoRepository<Goal, String> {
}
