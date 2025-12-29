package kz.bitlab.taskmanagement.services.impl;

import kz.bitlab.taskmanagement.dto.PermissionDTO;
import kz.bitlab.taskmanagement.dto.shortDto.PermissionShortDTO;
import kz.bitlab.taskmanagement.mappers.PermissionMapper;
import kz.bitlab.taskmanagement.models.Permission;
import kz.bitlab.taskmanagement.repositories.PermissionRepository;
import kz.bitlab.taskmanagement.services.PermissionService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class PermissionServiceImpl implements PermissionService{
    private final PermissionRepository permissionRepository;
    private final PermissionMapper permissionMapper;
    @Override
    public List<PermissionShortDTO> getAllPermissions(){
        List<Permission> permissions=permissionRepository.findAll();
        return permissionMapper.toShortDTOList(permissions);
    }

    @Override
    public PermissionDTO getPermissionById(Long id){
        Permission permission=permissionRepository.findById(id).orElse(null);
        if(permission==null) {
            return null;
        }
        return permissionMapper.toDTO(permission);
    }

    @Override
    public PermissionShortDTO createPermission(PermissionDTO permissionDTO){
        if(permissionRepository.existsByName(permissionDTO.getName())) {
            return null;
        }
        Permission permission=permissionMapper.toEntity(permissionDTO);
        Permission createdPermission=permissionRepository.save(permission);
        return permissionMapper.toShortDTO(createdPermission);
    }

    @Override
    public PermissionShortDTO updatePermission(Long id, PermissionDTO permissionDTO){
        Permission checkPermission=permissionRepository.findById(id).orElse(null);
        if(checkPermission==null){
            return null;
        }
        checkPermission.setName(permissionDTO.getName());
        Permission updatedPermission=permissionRepository.save(checkPermission);
        return permissionMapper.toShortDTO(updatedPermission);
    }

    @Override
    public boolean deletePermission(Long id){
        Permission checkPermission=permissionRepository.findById(id).orElse(null);
        if(checkPermission==null){
            return false;
        }
        permissionRepository.deleteById(id);
        return true;
    }
}
