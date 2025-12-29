package kz.bitlab.taskmanagement.repositories;

import kz.bitlab.taskmanagement.models.Task;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Transactional
@Repository
public interface TaskRepository extends JpaRepository<Task, Long> {
    List<Task> findByAssignedTo(Long userId);
    List<Task> findByCreatedBy(Long userId);
    List<Task> findByStatus(Integer status);
}
