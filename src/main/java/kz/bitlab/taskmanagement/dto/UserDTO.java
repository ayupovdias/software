package kz.bitlab.taskmanagement.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class UserDTO {
    private Long id;
    private String username;
    private String email;
    private String password;
    private Long permissionId;
    private ProfileDTO profile;
    private Boolean isAccountNonLocked;
    private Boolean isEnabled;
}

