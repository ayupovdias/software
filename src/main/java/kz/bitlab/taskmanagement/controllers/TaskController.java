package kz.bitlab.taskmanagement.controllers;

import kz.bitlab.taskmanagement.dto.TaskDTO;
import kz.bitlab.taskmanagement.dto.shortDto.TaskShortDTO;
import kz.bitlab.taskmanagement.services.TaskService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Objects;

@RestController
@RequiredArgsConstructor
@RequestMapping(value = "/tasks")
public class TaskController{

    private final TaskService taskService;
    @GetMapping
    @PreAuthorize("hasAnyRole('ADMIN', 'EMPLOYER')")
    public ResponseEntity<?> getAllTasks(){
        List<TaskShortDTO> tasks=taskService.getAllTasks();
        if(tasks.isEmpty()){
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        }
        return new ResponseEntity<>(tasks, HttpStatus.OK);
    }

    @GetMapping(value = "/{id}")
    public ResponseEntity<?> getTaskById(@PathVariable(value = "id") Long id){
        TaskDTO task = taskService.getTaskById(id);
        if (Objects.isNull(task)){
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
        return ResponseEntity.ok(task);
    }

    @GetMapping(value = "/assigned/{userId}")
    @PreAuthorize("hasAnyRole('USER', 'EMPLOYER', 'ADMIN')")
    public ResponseEntity<?> getTasksByAssignedUser(@PathVariable(value = "userId") Long userId){
        List<TaskShortDTO> tasks = taskService.getTasksByAssignedUser(userId);
        if(tasks.isEmpty()){
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        }
        return new ResponseEntity<>(tasks, HttpStatus.OK);
    }

    @PostMapping
    @PreAuthorize("hasRole('EMPLOYER')")
    public ResponseEntity<?> createTask(@RequestBody TaskDTO taskDTO){
        TaskShortDTO createdTask=taskService.createTask(taskDTO);
        return new ResponseEntity<>(createdTask, HttpStatus.CREATED);
    }

    @PutMapping(value = "/{id}")
    @PreAuthorize("hasRole('EMPLOYER')")
    public ResponseEntity<?> updateTask(@PathVariable(value = "id") Long id,
                                        @RequestBody TaskDTO taskDTO){
        TaskShortDTO updatedTask = taskService.updateTask(id, taskDTO);
        if(Objects.isNull(updatedTask)){
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
        return ResponseEntity.ok(updatedTask);
    }

    @DeleteMapping(value = "/{id}")
    @PreAuthorize("hasRole('EMPLOYER')")
    public ResponseEntity<?> deleteTask(@PathVariable(value = "id") Long id){
        boolean deleted = taskService.deleteTask(id);
        if(!deleted){
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
        return ResponseEntity.ok(HttpStatus.OK);
    }

    @PutMapping(value = "/{taskId}/assign/{userId}")
    @PreAuthorize("hasRole('EMPLOYER')")
    public ResponseEntity<?> assignTask(@PathVariable(value = "taskId") Long taskId,
                                        @PathVariable(value = "userId") Long userId){
        TaskShortDTO updatedTask=taskService.assignTask(taskId, userId);
        if(Objects.isNull(updatedTask)){
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
        return ResponseEntity.ok(updatedTask);
    }

    @PutMapping(value = "/{id}/status/{status}")
    @PreAuthorize("hasRole('USER')")
    public ResponseEntity<?> updateTaskStatus(@PathVariable(value = "id") Long id,
                                              @PathVariable(value = "status") Integer status){
        TaskShortDTO updatedTask=taskService.updateTaskStatus(id, status);
        if(Objects.isNull(updatedTask)){
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
        return ResponseEntity.ok(updatedTask);
    }
}
