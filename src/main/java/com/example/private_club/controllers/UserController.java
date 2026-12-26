package com.example.private_club.controllers;

import com.example.private_club.dto.UserCreateDTO;
import com.example.private_club.dto.UserDTO;
import com.example.private_club.dto.UserUpdateDTO;
import com.example.private_club.service.UserService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.util.UriComponentsBuilder;

import java.net.URI;
import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/users")
public class UserController {
    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping("/users")
    public List<UserDTO> getUsers() {
        return userService.getAllUsers();
    }

    @GetMapping("/{id}")
    @ResponseStatus(HttpStatus.OK)
    public UserDTO showUser(@PathVariable UUID id) {
        return userService.getUser(id);
    }

    @PostMapping
    public ResponseEntity<UserDTO> registerUser(
            @Valid @RequestBody UserCreateDTO data,
            UriComponentsBuilder builder) {

        UserDTO created = userService.createUser(data);

        URI location = builder
                .path("/api/v1/users/{id}")
                .build(created.id());

        return ResponseEntity.created(location).body(created);
    }

    @PutMapping("/{id}")
    @ResponseStatus(HttpStatus.OK)
    public UserDTO update(@Valid @RequestBody UserUpdateDTO data, @PathVariable UUID  id) {
        return userService.updateUser(data, id);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable UUID id) {
        userService.deleteUser(id);
    }
}

