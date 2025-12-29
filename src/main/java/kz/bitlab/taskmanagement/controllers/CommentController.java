package kz.bitlab.taskmanagement.controllers;

import kz.bitlab.taskmanagement.dto.CommentDTO;
import kz.bitlab.taskmanagement.dto.shortDto.CommentShortDTO;
import kz.bitlab.taskmanagement.services.CommentService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping(value = "/comments")
public class CommentController{

    private final CommentService commentService;

    @GetMapping(value = "/task/{taskId}")
    public ResponseEntity<?> getCommentsByTask(@PathVariable(value = "taskId") Long taskId){
        List<CommentShortDTO> comments=commentService.getCommentsByTask(taskId);

        if(comments.isEmpty()){
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        }
        return new ResponseEntity<>(comments, HttpStatus.OK);
    }

    @PostMapping
    @PreAuthorize("hasRole('USER')")
    public ResponseEntity<?> createComment(@RequestBody CommentDTO commentDTO){
        CommentShortDTO createdComment=commentService.createComment(commentDTO);
        return new ResponseEntity<>(createdComment, HttpStatus.CREATED);
    }

    @DeleteMapping(value = "/{id}")
    @PreAuthorize("hasRole('USER')")
    public ResponseEntity<?> deleteComment(@PathVariable(value = "id") Long id){
        boolean deleted=commentService.deleteComment(id);
        if(!deleted){
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
        return ResponseEntity.ok(HttpStatus.OK);
    }
}
