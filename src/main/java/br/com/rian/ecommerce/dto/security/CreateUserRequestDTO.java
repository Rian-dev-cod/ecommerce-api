package br.com.rian.ecommerce.dto.security;

import lombok.Data;

@Data
public class CreateUserRequestDTO {

    private String name;
    private String email;
    private String password;
    private Long roleId;

}