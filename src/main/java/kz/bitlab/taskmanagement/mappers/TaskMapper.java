package kz.bitlab.taskmanagement.mappers;

import kz.bitlab.taskmanagement.dto.TaskDTO;
import kz.bitlab.taskmanagement.dto.shortDto.TaskShortDTO;
import kz.bitlab.taskmanagement.models.Task;
import org.mapstruct.Mapper;

import java.util.List;

@Mapper(componentModel = "spring")
public interface TaskMapper {

    TaskDTO toDTO(Task task);
    TaskShortDTO toShortDTO(Task task);
    Task toEntity(TaskDTO taskDTO);

    List<TaskDTO> toDTOList(List<Task> tasks);
    List<TaskShortDTO> toShortDTOList(List<Task> tasks);
}
