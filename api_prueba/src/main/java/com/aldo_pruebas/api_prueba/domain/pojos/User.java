package com.aldo_pruebas.api_prueba.domain.pojos;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Builder
public class User {
    private long id;
    private String username;
    private String email;
}
