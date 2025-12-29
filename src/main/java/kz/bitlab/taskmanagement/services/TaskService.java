package kz.bitlab.taskmanagement.services;

import kz.bitlab.taskmanagement.dto.TaskDTO;
import kz.bitlab.taskmanagement.dto.shortDto.TaskShortDTO;

import java.util.List;

public interface TaskService {
    List<TaskShortDTO> getAllTasks();
    TaskDTO getTaskById(Long id);
    List<TaskShortDTO> getTasksByAssignedUser(Long userId);
    List<TaskShortDTO> getTasksByCreator(Long userId);
    TaskShortDTO createTask(TaskDTO taskDTO);
    TaskShortDTO updateTask(Long id, TaskDTO taskDTO);
    boolean deleteTask(Long id);
    TaskShortDTO assignTask(Long taskId, Long userId);
    TaskShortDTO updateTaskStatus(Long taskId, Integer status);
}
