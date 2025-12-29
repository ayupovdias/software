package kz.bitlab.taskmanagement.services;

import kz.bitlab.taskmanagement.dto.PermissionDTO;
import kz.bitlab.taskmanagement.dto.shortDto.PermissionShortDTO;

import java.util.List;

public interface PermissionService {
    List<PermissionShortDTO> getAllPermissions();
    PermissionDTO getPermissionById(Long id);
    PermissionShortDTO createPermission(PermissionDTO permissionDTO);
    PermissionShortDTO updatePermission(Long id, PermissionDTO permissionDTO);
    boolean deletePermission(Long id);
}
