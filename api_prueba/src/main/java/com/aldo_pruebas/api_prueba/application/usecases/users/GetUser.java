package com.aldo_pruebas.api_prueba.application.usecases.users;

import com.aldo_pruebas.api_prueba.domain.pojos.User;

public interface GetUser {
    User getUserById(long id);
}
