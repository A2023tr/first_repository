package com.aldo_pruebas.api_prueba.infra.adapters.in.controllers;


import com.aldo_pruebas.api_prueba.application.services.UserService;
import com.aldo_pruebas.api_prueba.domain.pojos.User;
import com.aldo_pruebas.api_prueba.infra.adapters.in.controllers.dto.UserDto;
import com.aldo_pruebas.api_prueba.infra.adapters.in.controllers.mapper.UserMapper;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

@RestController(value = "/user")

public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }


    @GetMapping("/{id}")
    public ResponseEntity<UserDto> getUser(@PathVariable Long id) {
        User userById = userService.getUserById(id);
        UserDto userDto = UserMapper.toUserDto(userById);
        return ResponseEntity.ok(userDto);
    }
}
