package kz.bitlab.taskmanagement.mappers;

import kz.bitlab.taskmanagement.dto.PermissionDTO;
import kz.bitlab.taskmanagement.dto.shortDto.PermissionShortDTO;
import kz.bitlab.taskmanagement.models.Permission;
import org.mapstruct.Mapper;

import java.util.List;

@Mapper(componentModel = "spring")
public interface PermissionMapper {

    PermissionDTO toDTO(Permission permission);
    PermissionShortDTO toShortDTO(Permission permission);
    Permission toEntity(PermissionDTO permissionDTO);

    List<PermissionDTO> toDTOList(List<Permission> permissions);
    List<PermissionShortDTO> toShortDTOList(List<Permission> permissions);
}
