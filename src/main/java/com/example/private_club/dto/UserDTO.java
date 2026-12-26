package com.example.private_club.dto;


import java.util.UUID;

public record UserDTO(UUID id,
                      String firstName,
                      String lastName,
                      String email) {
}