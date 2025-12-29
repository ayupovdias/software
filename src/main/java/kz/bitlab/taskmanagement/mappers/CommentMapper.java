package kz.bitlab.taskmanagement.mappers;

import kz.bitlab.taskmanagement.dto.CommentDTO;
import kz.bitlab.taskmanagement.dto.shortDto.CommentShortDTO;
import kz.bitlab.taskmanagement.models.Comment;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel="spring")
public interface CommentMapper {

    @Mapping(source ="task.id", target="taskId")
    @Mapping(source="user.id", target="userId")
    CommentDTO toDTO(Comment comment);

    @Mapping(source="user.username", target="username")
    CommentShortDTO toShortDTO(Comment comment);

    @Mapping(source="taskId", target="task.id")
    @Mapping(source="userId", target="user.id")
    Comment toEntity(CommentDTO commentDTO);
}
