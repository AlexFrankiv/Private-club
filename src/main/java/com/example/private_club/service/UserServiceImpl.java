package com.example.private_club.service;

import com.example.private_club.dto.UserCreateDTO;
import com.example.private_club.dto.UserDTO;
import com.example.private_club.dto.UserUpdateDTO;
import com.example.private_club.excepction.ResourceNotFoundException;
import com.example.private_club.excepction.UserNotFoundException;
import com.example.private_club.mapper.UserMapper;
import com.example.private_club.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;

    @Override
    public List<UserDTO> getAllUsers() {

        return userRepository.findAll().stream()
                .map(UserMapper::toDto)
                .toList();
    }

    @Override
    public UserDTO getUser(UUID id) {
        var user = userRepository.findById(id)
                .orElseThrow(() -> new UserNotFoundException("Пользователь с id - " + id + "не найден!"));
        return UserMapper.toDto(user);
    }

    @Override
    public UserDTO createUser(UserCreateDTO data) {
        var user = UserMapper.toEntityFromCreate(data);
        userRepository.save(user);
        var userDto = UserMapper.toDto(user);
        return userDto;
    }

    @Override
    public UserDTO updateUser(UserUpdateDTO data, UUID id) {
        var user = userRepository.findById(id)
                .orElseThrow(() -> new UserNotFoundException("Пользователь с id - " + id + "не найден!"));
        UserMapper.updateEntity(data, user);
        userRepository.save(user);
        var userDto = UserMapper.toDto(user);
        return userDto;
    }

    @Override
    public void deleteUser(UUID id) {
        userRepository.deleteById(id);
    }
}
