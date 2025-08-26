package com.aldo_pruebas.api_prueba.application.services;

import com.aldo_pruebas.api_prueba.application.ports.UserRepository;
import com.aldo_pruebas.api_prueba.application.usecases.users.GetUser;
import com.aldo_pruebas.api_prueba.domain.pojos.User;
import org.springframework.stereotype.Service;

@Service
public class UserService implements GetUser {

    private final UserRepository userRepository;

    public UserService(UserRepository userRepository){
        this.userRepository =userRepository;
    }

    @Override
    public User getUserById(long id) {
        return userRepository.getUserById(id);
    }
}
