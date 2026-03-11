package br.com.rian.ecommerce.controller.role;

import br.com.rian.ecommerce.model.permission.Permission;
import br.com.rian.ecommerce.model.role.Role;
import br.com.rian.ecommerce.service.role.RoleService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Set;

@RestController
@RequestMapping("/roles")
@RequiredArgsConstructor
public class RoleController {

    private final RoleService roleService;

    @PostMapping
    @PreAuthorize("hasAuthority('CREATE_ROLE')")
    public ResponseEntity<Role> createRole(@RequestBody Role role){

        Role createdRole = roleService.createRole(role.getName());

        return ResponseEntity.ok(createdRole);
    }

    @GetMapping
    @PreAuthorize("hasAuthority('VIEW_ROLES')")
    public ResponseEntity<List<Role>> getAllRoles(){

        return ResponseEntity.ok(roleService.findAllRoles());
    }

    @GetMapping("/{id}")
    @PreAuthorize("hasAuthority('VIEW_ROLES')")
    public ResponseEntity<Role> getRoleById(@PathVariable Long id){

        return ResponseEntity.ok(roleService.findRoleById(id));
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasAuthority('UPDATE_ROLE')")
    public ResponseEntity<Role> updateRole(
            @PathVariable Long id,
            @RequestBody Role role){

        Role updated = roleService.updateRole(id, role.getName());

        return ResponseEntity.ok(updated);
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasAuthority('DELETE_ROLE')")
    public ResponseEntity<Void> deleteRole(@PathVariable Long id){

        roleService.deleteRole(id);

        return ResponseEntity.ok().build();
    }

    @PostMapping("/{roleId}/permissions/{permissionId}")
    @PreAuthorize("hasAuthority('UPDATE_ROLE')")
    public ResponseEntity<Role> addPermissionToRole(
            @PathVariable Long roleId,
            @PathVariable Long permissionId){

        return ResponseEntity.ok(
                roleService.addPermissionToRole(roleId, permissionId)
        );
    }

    @DeleteMapping("/{roleId}/permissions/{permissionId}")
    @PreAuthorize("hasAuthority('UPDATE_ROLE')")
    public ResponseEntity<Role> removePermissionFromRole(
            @PathVariable Long roleId,
            @PathVariable Long permissionId){

        return ResponseEntity.ok(
                roleService.removePermissionFromRole(roleId, permissionId)
        );
    }

    @GetMapping("/{id}/permissions")
    @PreAuthorize("hasAuthority('VIEW_ROLES')")
    public ResponseEntity<Set<Permission>> getRolePermissions(@PathVariable Long id){

        return ResponseEntity.ok(
                roleService.findRoleById(id).getPermissions()
        );
    }
}