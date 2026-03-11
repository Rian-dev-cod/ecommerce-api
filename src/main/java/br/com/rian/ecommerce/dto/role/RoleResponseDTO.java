package br.com.rian.ecommerce.dto.role;

import br.com.rian.ecommerce.dto.permission.PermissionResponseDTO;
import lombok.*;

import java.util.Set;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class RoleResponseDTO {

    private Long id;

    private String name;

    private Set<PermissionResponseDTO> permissions;

}