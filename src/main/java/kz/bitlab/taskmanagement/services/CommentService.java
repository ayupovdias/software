package kz.bitlab.taskmanagement.services;

import kz.bitlab.taskmanagement.dto.CommentDTO;
import kz.bitlab.taskmanagement.dto.shortDto.CommentShortDTO;

import java.util.List;

public interface CommentService {
    List<CommentShortDTO> getCommentsByTask(Long taskId);
    CommentDTO getCommentById(Long id);
    CommentShortDTO createComment(CommentDTO commentDTO);
    boolean deleteComment(Long id);
}
