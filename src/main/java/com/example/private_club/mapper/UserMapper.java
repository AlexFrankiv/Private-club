package com.example.private_club.mapper;

import com.example.private_club.dto.UserCreateDTO;
import com.example.private_club.dto.UserDTO;
import com.example.private_club.dto.UserUpdateDTO;
import com.example.private_club.entities.User;

public class UserMapper {

    public static UserDTO toDto(User user) {
        return new UserDTO(
                user.getId(),
                user.getFirstName(),
                user.getLastName(),
                user.getEmail());
    }

    public static User toEntityFromCreate(UserCreateDTO dto) {
        User user = new User();
        user.setFirstName(dto.firstName());
        user.setLastName(dto.lastName());
        user.setEmail(dto.email());
        return user;
    }

    public static void updateEntity(UserUpdateDTO dto, User user) {
        if (dto.firstName() != null) {
            user.setFirstName(dto.firstName());
        }
        if (dto.lastName() != null) {
            user.setLastName(dto.lastName());
        }
        if (dto.email() != null) {
            user.setEmail(dto.email());
        }
    }
}
