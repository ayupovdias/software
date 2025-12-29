package kz.bitlab.taskmanagement.services.impl;

import kz.bitlab.taskmanagement.dto.CommentDTO;
import kz.bitlab.taskmanagement.dto.shortDto.CommentShortDTO;
import kz.bitlab.taskmanagement.mappers.CommentMapper;
import kz.bitlab.taskmanagement.models.Comment;
import kz.bitlab.taskmanagement.repositories.CommentRepository;
import kz.bitlab.taskmanagement.services.CommentService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CommentServiceImpl implements CommentService{

    private final CommentRepository commentRepository;
    private final CommentMapper commentMapper;

    @Override
    public List<CommentShortDTO> getCommentsByTask(Long taskId){
        List<Comment> comments=commentRepository.findByTaskId(taskId);
        return comments.stream()
                .map(commentMapper::toShortDTO)
                .toList();
    }

    @Override
    public CommentDTO getCommentById(Long id){
        Comment comment=commentRepository.findById(id).orElse(null);
        if (comment==null) {
            return null;
        }
        return commentMapper.toDTO(comment);
    }

    @Override
    public CommentShortDTO createComment(CommentDTO commentDTO){
        Comment comment=commentMapper.toEntity(commentDTO);
        Comment createdComment=commentRepository.save(comment);
        return commentMapper.toShortDTO(createdComment);
    }

    @Override
    public boolean deleteComment(Long id){
        Comment checkComment=commentRepository.findById(id).orElse(null);
        if (checkComment==null) {
            return false;
        }
        commentRepository.deleteById(id);
        return true;
    }
}
