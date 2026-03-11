package br.com.rian.ecommerce.config;

import br.com.rian.ecommerce.model.permission.Permission;
import br.com.rian.ecommerce.model.role.Role;
import br.com.rian.ecommerce.repository.PermissionRepository;
import br.com.rian.ecommerce.repository.RoleRepository;

import lombok.RequiredArgsConstructor;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.HashSet;
import java.util.Set;

@Component
@RequiredArgsConstructor
public class DatabaseSeeder implements CommandLineRunner {

    private final PermissionRepository permissionRepository;
    private final RoleRepository roleRepository;

    @Override
    public void run(String... args) {

        Permission createUser = createPermission("CREATE_USER");
        Permission deleteUser = createPermission("DELETE_USER");
        Permission updateUser = createPermission("UPDATE_USER");
        Permission viewUsers = createPermission("VIEW_USERS");

        Permission createProduct = createPermission("CREATE_PRODUCT");
        Permission deleteProduct = createPermission("DELETE_PRODUCT");
        Permission updateProduct = createPermission("UPDATE_PRODUCT");
        Permission viewProducts = createPermission("VIEW_PRODUCTS");

        Permission createRole = createPermission("CREATE_ROLE");
        Permission deleteRole = createPermission("DELETE_ROLE");
        Permission updateRole = createPermission("UPDATE_ROLE");
        Permission viewRoles = createPermission("VIEW_ROLES");

        Permission createPerm = createPermission("CREATE_PERMISSION");
        Permission deletePerm = createPermission("DELETE_PERMISSION");
        Permission updatePerm = createPermission("UPDATE_PERMISSION");
        Permission viewPerm = createPermission("VIEW_PERMISSIONS");

        Permission createCompany = createPermission("CREATE_COMPANY");
        Permission deleteCompany = createPermission("DELETE_COMPANY");
        Permission updateCompany = createPermission("UPDATE_COMPANY");
        Permission viewCompanies = createPermission("VIEW_COMPANIES");

        Permission createCategory = createPermission("CREATE_CATEGORY");
        Permission deleteCategory = createPermission("DELETE_CATEGORY");
        Permission updateCategory = createPermission("UPDATE_CATEGORY");
        Permission viewCategories = createPermission("VIEW_CATEGORIES");


        Role adminRole = roleRepository.findByName("ROLE_ADMIN")
                .orElseGet(() ->
                        roleRepository.save(
                                Role.builder()
                                        .name("ROLE_ADMIN")
                                        .permissions(new HashSet<>())
                                        .build()
                        )
                );

        Role userRole = roleRepository.findByName("ROLE_USER")
                .orElseGet(() ->
                        roleRepository.save(
                                Role.builder()
                                        .name("ROLE_USER")
                                        .permissions(new HashSet<>())
                                        .build()
                        )
                );


        adminRole.setPermissions(Set.of(

                createUser,
                deleteUser,
                updateUser,
                viewUsers,

                createProduct,
                deleteProduct,
                updateProduct,
                viewProducts,

                createRole,
                deleteRole,
                updateRole,
                viewRoles,

                createPerm,
                deletePerm,
                updatePerm,
                viewPerm,

                createCompany,
                deleteCompany,
                updateCompany,
                viewCompanies,

                createCategory,
                deleteCategory,
                updateCategory,
                viewCategories
        ));

        roleRepository.save(adminRole);


        userRole.setPermissions(Set.of(
                viewProducts,
                viewCategories
        ));

        roleRepository.save(userRole);
    }


    private Permission createPermission(String name){

        return permissionRepository.findByName(name)
                .orElseGet(() ->
                        permissionRepository.save(
                                Permission.builder()
                                        .name(name)
                                        .build()
                        )
                );
    }
}