package se.iths.vincent.labb3.model.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import se.iths.vincent.labb3.model.Task;

public interface TaskRepository extends JpaRepository<Task, Integer> {
}
