package kz.bitlab.taskmanagement.services;

import kz.bitlab.taskmanagement.dto.UserDTO;
import kz.bitlab.taskmanagement.dto.shortDto.UserShortDTO;
import org.springframework.security.core.userdetails.UserDetailsService;
import java.util.List;

public interface UserService extends UserDetailsService{
    List<UserShortDTO> getAllUsers();
    UserDTO getUserById(Long id);
    UserShortDTO createUser(UserDTO userDTO);
    UserShortDTO updateUser(Long id, UserDTO userDTO);
    boolean deleteUser(Long id);
    boolean toggleUserLock(Long id);
    UserShortDTO changeUserPermission(Long userId, Long permissionId);
}
