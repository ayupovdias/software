package kz.bitlab.taskmanagement.controllers;

import kz.bitlab.taskmanagement.dto.UserDTO;
import kz.bitlab.taskmanagement.dto.shortDto.UserShortDTO;
import kz.bitlab.taskmanagement.services.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Objects;

@RestController
@RequiredArgsConstructor
@RequestMapping(value = "/users")
@PreAuthorize("hasRole('ADMIN')")
public class UserController{

    private final UserService userService;
    @GetMapping
    public ResponseEntity<?> getAllUsers(){
        List<UserShortDTO> users=userService.getAllUsers();
        if(users.isEmpty()){
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        }
        return new ResponseEntity<>(users, HttpStatus.OK);
    }

    @GetMapping(value = "/{id}")
    public ResponseEntity<?> getUserById(@PathVariable(value = "id") Long id){
        UserDTO user=userService.getUserById(id);
        if(Objects.isNull(user)){
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
        return ResponseEntity.ok(user);
    }

    @PostMapping
    public ResponseEntity<?> createUser(@RequestBody UserDTO userDTO){
        UserShortDTO createdUser=userService.createUser(userDTO);
        if (Objects.isNull(createdUser)){
            return new ResponseEntity<>("User with this email or username already exists",
                    HttpStatus.BAD_REQUEST);
        }
        return new ResponseEntity<>(createdUser, HttpStatus.CREATED);
    }

    @PutMapping(value = "/{id}")
    public ResponseEntity<?> updateUser(@PathVariable(value = "id") Long id,
                                        @RequestBody UserDTO userDTO){
        UserShortDTO updatedUser=userService.updateUser(id, userDTO);
        if (Objects.isNull(updatedUser)){
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
        return ResponseEntity.ok(updatedUser);
    }

    @DeleteMapping(value = "/{id}")
    public ResponseEntity<?> deleteUser(@PathVariable(value = "id") Long id){
        boolean deleted=userService.deleteUser(id);
        if(!deleted){
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
        return ResponseEntity.ok(HttpStatus.OK);
    }

    @PutMapping(value = "/{id}/lock")
    public ResponseEntity<?> toggleUserLock(@PathVariable(value = "id") Long id){
        boolean toggled=userService.toggleUserLock(id);
        if (!toggled) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
        return ResponseEntity.ok(HttpStatus.OK);
    }
    @PutMapping(value = "/{userId}/permission/{permissionId}")
    public ResponseEntity<?> changeUserPermission(@PathVariable(value = "userId") Long userId,
                                                  @PathVariable(value = "permissionId") Long permissionId) {
        UserShortDTO updatedUser = userService.changeUserPermission(userId, permissionId);
        if (Objects.isNull(updatedUser)) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
        return ResponseEntity.ok(updatedUser);
    }
}
