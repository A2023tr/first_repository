package com.aldo_pruebas.api_prueba.application.ports;

import com.aldo_pruebas.api_prueba.domain.pojos.User;

public interface UserRepository {
    User getUserById(long id);
}
