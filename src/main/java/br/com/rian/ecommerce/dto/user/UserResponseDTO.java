package br.com.rian.ecommerce.dto.user;

import br.com.rian.ecommerce.dto.role.RoleResponseDTO;
import lombok.*;

import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class UserResponseDTO {

    private Long id;

    private String name;

    private String email;

    private RoleResponseDTO role;

    private LocalDateTime createdAt;

}