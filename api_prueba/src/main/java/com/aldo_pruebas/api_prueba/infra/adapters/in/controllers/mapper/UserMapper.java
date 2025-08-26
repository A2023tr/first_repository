package com.aldo_pruebas.api_prueba.infra.adapters.in.controllers.mapper;

import com.aldo_pruebas.api_prueba.domain.pojos.User;
import com.aldo_pruebas.api_prueba.infra.adapters.in.controllers.dto.UserDto;

public class UserMapper {

    public static UserDto toUserDto(User user) {
        return UserDto.builder()
                .username(user.getUsername())
                .email(user.getEmail())
                .id(user.getId())
                .build();
    }
}
