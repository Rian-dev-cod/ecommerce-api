package br.com.rian.ecommerce.dto.role;

import lombok.*;

import java.util.Set;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class RoleRequestDTO {

    private String name;

    private Set<Long> permissionIds;

}