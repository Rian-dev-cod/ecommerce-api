package br.com.rian.ecommerce.service.role;

import br.com.rian.ecommerce.exception.ResourceNotFoundException;
import br.com.rian.ecommerce.model.permission.Permission;
import br.com.rian.ecommerce.model.role.Role;
import br.com.rian.ecommerce.repository.PermissionRepository;
import br.com.rian.ecommerce.repository.RoleRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.HashSet;
import java.util.List;

@Service
@RequiredArgsConstructor
public class RoleService {

    private final RoleRepository roleRepository;
    private final PermissionRepository permissionRepository;

    public Role createRole(String name){

        if(roleRepository.findByName(name).isPresent()){
            throw new RuntimeException("Role já existe");
        }

        Role role = Role.builder()
                .name(name)
                .permissions(new HashSet<>())
                .build();

        return roleRepository.save(role);
    }

    public List<Role> findAllRoles(){
        return roleRepository.findAll();
    }

    public Role findRoleById(Long id){

        return roleRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Role não encontrada"));
    }

    public Role updateRole(Long id, String name){

        Role role = findRoleById(id);

        role.setName(name);

        return roleRepository.save(role);
    }

    public void deleteRole(Long id){

        Role role = findRoleById(id);

        roleRepository.delete(role);
    }

    public Role addPermissionToRole(Long roleId, Long permissionId){

        Role role = findRoleById(roleId);

        Permission permission = permissionRepository.findById(permissionId)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Permissão não encontrada"));

        role.getPermissions().add(permission);

        return roleRepository.save(role);
    }

    public Role removePermissionFromRole(Long roleId, Long permissionId){

        Role role = findRoleById(roleId);

        Permission permission = permissionRepository.findById(permissionId)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Permissão não encontrada"));

        role.getPermissions().remove(permission);

        return roleRepository.save(role);
    }

}