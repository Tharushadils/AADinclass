package lk.ijse.demo.service.impl;

import lk.ijse.demo.dto.UserDTO;
import lk.ijse.demo.entity.User;
import lk.ijse.demo.repository.UserRepository;
import lk.ijse.demo.service.UserService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
@Slf4j
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;

    public UserServiceImpl(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Override
    public void saveUser(UserDTO userDTO) {
        log.info("Saving employee/user: {}", userDTO.getName());
        try {
            User user = new User();
            user.setName(userDTO.getName());
            user.setRole(userDTO.getRole());
            userRepository.save(user);
        } catch (Exception e) {
            log.error("Error saving user: {}", e.getMessage());
            throw e;
        }
    }

    @Override
    public List<UserDTO> getAllUsers() {
        log.info("Fetching all users");
        List<UserDTO> dtoList = new ArrayList<>();
        try {
            List<User> users = userRepository.findAll();
            for (User user : users) {
                UserDTO dto = new UserDTO();
                dto.setId(user.getId());
                dto.setName(user.getName());
                dto.setRole(user.getRole());
                dtoList.add(dto);
            }
        } catch (Exception e) {
            log.error("Error getting users: {}", e.getMessage());
        }
        return dtoList;
    }

    @Override
    public UserDTO updateUser(UserDTO userDTO) {
        log.info("Updating user with id: {}", userDTO.getId());
        try {
            Optional<User> optionalUser = userRepository.findById(userDTO.getId());
            if (optionalUser.isEmpty()) {
                throw new RuntimeException("User not found");
            }
            User user = optionalUser.get();
            user.setName(userDTO.getName());
            user.setRole(userDTO.getRole());

            userRepository.save(user);
            return userDTO;
        } catch (Exception e) {
            log.error("Error updating user: {}", e.getMessage());
            throw e;
        }
    }

    @Override
    public UserDTO getUserById(Long id) {
        log.info("Fetching user details for id: {}", id);
        try {
            Optional<User> optionalUser = userRepository.findById(id);
            if (optionalUser.isEmpty()) {
                throw new RuntimeException("User not found");
            }
            User user = optionalUser.get();
            UserDTO dto = new UserDTO();
            dto.setId(user.getId());
            dto.setName(user.getName());
            dto.setRole(user.getRole());
            return dto;
        } catch (Exception e) {
            log.error("Error getting user by id: {}", e.getMessage());
            throw new RuntimeException(e);
        }
    }
}