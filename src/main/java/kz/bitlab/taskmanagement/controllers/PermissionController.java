package kz.bitlab.taskmanagement.controllers;

import kz.bitlab.taskmanagement.dto.PermissionDTO;
import kz.bitlab.taskmanagement.dto.shortDto.PermissionShortDTO;
import kz.bitlab.taskmanagement.services.PermissionService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Objects;

@RestController
@RequiredArgsConstructor
@RequestMapping(value = "/permissions")
@PreAuthorize("hasRole('ADMIN')")
public class PermissionController{

    private final PermissionService permissionService;

    @GetMapping
    public ResponseEntity<?> getAllPermissions(){
        List<PermissionShortDTO> permissions = permissionService.getAllPermissions();
        if(permissions.isEmpty()){
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        }
        return new ResponseEntity<>(permissions, HttpStatus.OK);
    }

    @GetMapping(value = "/{id}")
    public ResponseEntity<?> getPermissionById(@PathVariable(value = "id") Long id){
        PermissionDTO permission = permissionService.getPermissionById(id);
        if (Objects.isNull(permission)){
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
        return ResponseEntity.ok(permission);
    }

    @PostMapping
    public ResponseEntity<?> createPermission(@RequestBody PermissionDTO permissionDTO){
        PermissionShortDTO createdPermission = permissionService.createPermission(permissionDTO);
        if (Objects.isNull(createdPermission)){
            return new ResponseEntity<>("Permission with this name already exists",
                    HttpStatus.BAD_REQUEST);
        }
        return new ResponseEntity<>(createdPermission, HttpStatus.CREATED);
    }

    @PutMapping(value = "/{id}")
    public ResponseEntity<?> updatePermission(@PathVariable(value = "id") Long id,
                                              @RequestBody PermissionDTO permissionDTO){
        PermissionShortDTO updatedPermission=permissionService.updatePermission(id, permissionDTO);
        if (Objects.isNull(updatedPermission)){
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
        return ResponseEntity.ok(updatedPermission);
    }

    @DeleteMapping(value = "/{id}")
    public ResponseEntity<?> deletePermission(@PathVariable(value = "id") Long id){
        boolean deleted = permissionService.deletePermission(id);
        if(!deleted){
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
        return ResponseEntity.ok(HttpStatus.OK);
    }
}
