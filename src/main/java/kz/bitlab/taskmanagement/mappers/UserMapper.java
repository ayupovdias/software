package kz.bitlab.taskmanagement.mappers;

import kz.bitlab.taskmanagement.dto.UserDTO;
import kz.bitlab.taskmanagement.dto.shortDto.UserShortDTO;
import kz.bitlab.taskmanagement.models.User;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;

@Mapper(componentModel="spring")
public interface UserMapper {

    @Mapping(source="permission.id", target="permissionId")
    UserDTO toDTO(User user);

    @Mapping(source="permissionId", target="permission.id")
    @Mapping(target = "id", ignore = true)
    User toEntity(UserDTO userDTO);

    @Mapping(source="permission.id", target="permissionId")
    UserShortDTO toShortDTO(User user);

    List<UserDTO> toDTOList(List<User> users);
    List<UserShortDTO> toShortDTOList(List<User> users);
}
