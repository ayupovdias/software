package kz.bitlab.taskmanagement.services.impl;

import kz.bitlab.taskmanagement.dto.TaskDTO;
import kz.bitlab.taskmanagement.dto.shortDto.TaskShortDTO;
import kz.bitlab.taskmanagement.mappers.TaskMapper;
import kz.bitlab.taskmanagement.models.Task;
import kz.bitlab.taskmanagement.repositories.TaskRepository;
import kz.bitlab.taskmanagement.services.TaskService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class TaskServiceImpl implements TaskService {
    private final TaskRepository taskRepository;
    private final TaskMapper taskMapper;
    @Override
    public List<TaskShortDTO> getAllTasks(){
        List<Task> tasks=taskRepository.findAll();
        return taskMapper.toShortDTOList(tasks);
    }
    @Override
    public TaskDTO getTaskById(Long id){
        Task task=taskRepository.findById(id).orElse(null);
        if(task==null){
            return null;
        }
        return taskMapper.toDTO(task);
    }

    @Override
    public List<TaskShortDTO> getTasksByAssignedUser(Long userId){
        List<Task> tasks=taskRepository.findByAssignedTo(userId);
        return taskMapper.toShortDTOList(tasks);
    }
    @Override
    public List<TaskShortDTO> getTasksByCreator(Long userId){
        List<Task> tasks=taskRepository.findByCreatedBy(userId);
        return taskMapper.toShortDTOList(tasks);
    }

    @Override
    public TaskShortDTO createTask(TaskDTO taskDTO){
        Task task=taskMapper.toEntity(taskDTO);
        task.setStatus(0);
        task.setCreatedAt(LocalDateTime.now());
        task.setUpdatedAt(LocalDateTime.now());
        Task createdTask=taskRepository.save(task);
        return taskMapper.toShortDTO(createdTask);
    }

    @Override
    public TaskShortDTO updateTask(Long id, TaskDTO taskDTO){
        Task checkTask=taskRepository.findById(id).orElse(null);
        if(checkTask==null){
            return null;
        }
        checkTask.setTitle(taskDTO.getTitle());
        checkTask.setDescription(taskDTO.getDescription());
        checkTask.setStatus(taskDTO.getStatus());
        checkTask.setDeadline(taskDTO.getDeadline());
        checkTask.setAssignedTo(taskDTO.getAssignedTo());
        checkTask.setUpdatedAt(LocalDateTime.now());
        Task updatedTask = taskRepository.save(checkTask);
        return taskMapper.toShortDTO(updatedTask);
    }

    @Override
    public boolean deleteTask(Long id){
        Task checkTask=taskRepository.findById(id).orElse(null);
        if(checkTask==null){
            return false;
        }
        taskRepository.deleteById(id);
        return true;
    }

    @Override
    public TaskShortDTO assignTask(Long taskId, Long userId){
        Task task=taskRepository.findById(taskId).orElse(null);
        if(task==null){
            return null;
        }
        task.setAssignedTo(userId);
        task.setUpdatedAt(LocalDateTime.now());
        Task updatedTask=taskRepository.save(task);
        return taskMapper.toShortDTO(updatedTask);
    }

    @Override
    public TaskShortDTO updateTaskStatus(Long taskId, Integer status){
        Task task=taskRepository.findById(taskId).orElse(null);
        if(task==null){
            return null;
        }
        if (status<0 || status>2) {
            return null;
        }
        task.setStatus(status);
        task.setUpdatedAt(LocalDateTime.now());
        Task updatedTask = taskRepository.save(task);
        return taskMapper.toShortDTO(updatedTask);
    }
}
