package br.com.rian.ecommerce.dto.user;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class UserRequestDTO {

    private String name;

    private String email;

    private String password;

    private Long roleId;

}