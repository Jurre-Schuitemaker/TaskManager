package snow.taskmanager.api.repository;

import snow.taskmanager.api.model.Task;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

public interface TaskRepository extends JpaRepository<Task, Long> {
    List<Task> findByCompleted(boolean completed);
    List<Task> findByTitleContaining(String keyword);
    List<Task> findByTitleContainingAndCompleted(String keyword, boolean completed);
}
