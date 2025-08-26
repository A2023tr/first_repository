package com.aldo_pruebas.api_prueba.infra.adapters.out.db;

import com.aldo_pruebas.api_prueba.application.ports.UserRepository;
import com.aldo_pruebas.api_prueba.domain.pojos.User;
import org.springframework.stereotype.Repository;

import java.util.Map;

@Repository
public class UserInMemoryRepositoryImpl implements UserRepository {

    private static Map<Long, User> users = Map.of(
            1L, User.builder()
                            .id(1)
                                    .username("Aldo Trillo")
                                            .email("aldodanie@fake.com")
                    .build()
    );

    @Override
    public User getUserById(long id) {
        return users.get(id);
    }
}
