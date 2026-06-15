package lk.ijse.demo.controller;

import lk.ijse.demo.constant.CommonResponse;
import lk.ijse.demo.dto.UserDTO;
import lk.ijse.demo.service.UserService;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;

import java.util.List;

import static lk.ijse.demo.constant.ResponseMessage.SUCCESS;
import static lk.ijse.demo.constant.ResponseStatusCode.OPERATION_SUCCESS;

@RestController
@RequestMapping(value = "v1/users")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @PostMapping(produces = MediaType.APPLICATION_JSON_VALUE)
    public CommonResponse saveUser(@RequestBody UserDTO userDTO) {
        userService.saveUser(userDTO);
        return new CommonResponse(
                OPERATION_SUCCESS,
                "User saved successfully"
        );
    }

    @GetMapping(value = "/all", produces = MediaType.APPLICATION_JSON_VALUE)
    public CommonResponse getAllUsers() {
        List<UserDTO> users = userService.getAllUsers();
        return new CommonResponse(
                OPERATION_SUCCESS,
                users,
                SUCCESS
        );
    }

    @PutMapping(produces = MediaType.APPLICATION_JSON_VALUE)
    public CommonResponse updateUser(@RequestBody UserDTO userDTO) {
        UserDTO updatedUser = userService.updateUser(userDTO);
        return new CommonResponse(
                OPERATION_SUCCESS,
                updatedUser,
                SUCCESS
        );
    }

    @GetMapping(value = "/{id}", produces = MediaType.APPLICATION_JSON_VALUE)
    public CommonResponse getUserById(@PathVariable Long id) {
        UserDTO userDTO = userService.getUserById(id);
        return new CommonResponse(
                OPERATION_SUCCESS,
                userDTO,
                SUCCESS
        );
    }
}