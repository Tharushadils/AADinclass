package lk.ijse.demo.service;

import lk.ijse.demo.dto.UserDTO;
import java.util.List;

public interface UserService {
    void saveUser(UserDTO userDTO);
    List<UserDTO> getAllUsers();
    UserDTO updateUser(UserDTO userDTO);
    UserDTO getUserById(Long id);
}