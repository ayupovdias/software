package kz.bitlab.taskmanagement.dto.shortDto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class UserShortDTO {
    private Long id;
    private String username;
    private String email;
    private Long permissionId;
    private ProfileShortDTO profile;
    private Boolean isAccountNonLocked;
    private Boolean isEnabled;
}