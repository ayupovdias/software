package kz.bitlab.taskmanagement.repositories;

import kz.bitlab.taskmanagement.models.Comment;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Transactional
@Repository
public interface CommentRepository extends JpaRepository<Comment, Long> {
    List<Comment> findByTaskId(Long taskId);
    List<Comment> findByUserId(Long userId);
    List<Comment> findByTaskIdAndUserId(Long taskId, Long userId);
}
