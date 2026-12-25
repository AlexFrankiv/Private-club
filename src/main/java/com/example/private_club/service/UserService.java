package com.example.private_club.service;

import com.example.private_club.dto.UserCreateDTO;
import com.example.private_club.dto.UserDTO;
import com.example.private_club.dto.UserUpdateDTO;

import java.util.List;
import java.util.UUID;

public interface UserService {
    List<UserDTO> getAllUsers();
    UserDTO getUser(UUID id);
    UserDTO createUser(UserCreateDTO data);
    UserDTO updateUser(UserUpdateDTO data, UUID id);
    void deleteUser(UUID id);
}
