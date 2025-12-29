package kz.bitlab.taskmanagement.controllers;

import kz.bitlab.taskmanagement.dto.UserDTO;
import kz.bitlab.taskmanagement.dto.shortDto.UserShortDTO;
import kz.bitlab.taskmanagement.services.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.Objects;

@RestController
@RequiredArgsConstructor
@RequestMapping(value = "/auth")
public class AuthController{

    private final UserService userService;
    @PreAuthorize("isAnonymous()")
    @PostMapping(value = "/register")
    public ResponseEntity<?> register(@RequestBody UserDTO userDTO){
        userDTO.setPermissionId(3L);

        UserShortDTO createdUser=userService.createUser(userDTO);

        if (Objects.isNull(createdUser)){
            return new ResponseEntity<>("User with this email or username already exists",
                    HttpStatus.BAD_REQUEST);
        }
        return new ResponseEntity<>(createdUser, HttpStatus.CREATED);
    }
}