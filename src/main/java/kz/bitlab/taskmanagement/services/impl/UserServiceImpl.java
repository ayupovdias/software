package kz.bitlab.taskmanagement.services.impl;

import kz.bitlab.taskmanagement.dto.UserDTO;
import kz.bitlab.taskmanagement.dto.shortDto.UserShortDTO;
import kz.bitlab.taskmanagement.mappers.UserMapper;
import kz.bitlab.taskmanagement.models.Permission;
import kz.bitlab.taskmanagement.models.Profile;
import kz.bitlab.taskmanagement.models.User;
import kz.bitlab.taskmanagement.repositories.PermissionRepository;
import kz.bitlab.taskmanagement.repositories.ProfileRepository;
import kz.bitlab.taskmanagement.repositories.UserRepository;
import kz.bitlab.taskmanagement.services.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Objects;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {
    private final UserRepository userRepository;
    private final PermissionRepository permissionRepository;
    private final ProfileRepository profileRepository;
    private final UserMapper userMapper;
    private final PasswordEncoder passwordEncoder;


    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        User user=userRepository.findByEmail(username).orElse(null);
        if(user==null){
            throw new UsernameNotFoundException("User wasn't found with email "+ username);
        }
        return user;
    }
    @Override
    public List<UserShortDTO> getAllUsers() {
        List<User> users=userRepository.findAll();
        return userMapper.toShortDTOList(users);
    }

    @Override
    public UserDTO getUserById(Long id) {
        User user=userRepository.findById(id).orElse(null);
        if (user==null) {
            return null;
        }
        return userMapper.toDTO(user);
    }

    @Override
    public UserShortDTO createUser(UserDTO userDTO) {
        if(userRepository.existsByEmail(userDTO.getEmail()) ||
                userRepository.existsByUsername(userDTO.getUsername())) {
            return null;
        }
        User user=userMapper.toEntity(userDTO);
        user.setPassword(passwordEncoder.encode(userDTO.getPassword()));
        user.setUsername(userDTO.getUsername());
        if(userDTO.getPermissionId()!=null) {
            Permission permission=permissionRepository.findById(userDTO.getPermissionId()).orElse(null);
            user.setPermission(permission);
        }

        if(userDTO.getProfile()!=null) {
            Profile profile=profileRepository.findById(userDTO.getProfile().getId()).orElse(null);
            user.setProfile(profile);
        }

        User createdUser=userRepository.save(user);
        return userMapper.toShortDTO(createdUser);
    }

    @Override
    public UserShortDTO updateUser(Long id, UserDTO userDTO){
        User checkUser=userRepository.findById(id).orElse(null);
        if(checkUser==null){
            return null;
        }
        checkUser.setEmail(userDTO.getEmail());
        if(userDTO.getPassword()!=null){
            checkUser.setPassword(passwordEncoder.encode(userDTO.getPassword()));
        }
        if(userDTO.getUsername()!=null){
            checkUser.setUsername(userDTO.getUsername());
        }
        if(userDTO.getPermissionId() != null &&
                !Objects.equals(checkUser.getPermission().getId(), userDTO.getPermissionId())) {
            Permission permission = permissionRepository.findById(userDTO.getPermissionId()).orElse(null);
            if(permission!=null){
                checkUser.setPermission(permission);
            }
        }
        User updatedUser=userRepository.save(checkUser);
        return userMapper.toShortDTO(updatedUser);
    }

    @Override
    public boolean deleteUser(Long id){
        User checkUser=userRepository.findById(id).orElse(null);
        if(checkUser==null){
            return false;
        }
        userRepository.deleteById(id);
        return true;
    }

    @Override
    public boolean toggleUserLock(Long id){
        User checkUser=userRepository.findById(id).orElse(null);
        if(checkUser==null) {
            return false;
        }
        checkUser.setAccountNonLocked(!checkUser.isAccountNonLocked());
        userRepository.save(checkUser);
        return true;
    }

    @Override
    public UserShortDTO changeUserPermission(Long userId, Long permissionId){
        User user=userRepository.findById(userId).orElse(null);
        Permission permission=permissionRepository.findById(permissionId).orElse(null);
        if(user==null || permission==null) {
            return null;
        }
        user.setPermission(permission);
        User updatedUser=userRepository.save(user);
        return userMapper.toShortDTO(updatedUser);
    }
}
