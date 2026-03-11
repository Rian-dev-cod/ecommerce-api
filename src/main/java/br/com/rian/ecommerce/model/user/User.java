package br.com.rian.ecommerce.model.user;

import br.com.rian.ecommerce.model.permission.Permission;
import br.com.rian.ecommerce.model.role.Role;
import jakarta.persistence.*;
import lombok.*;

import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import java.time.LocalDateTime;
import java.util.Collection;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

@Entity
@Table(name = "users")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class User implements UserDetails {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    @Column(unique = true, nullable = false)
    private String email;

    private String password;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "role_id")
    private Role role;

    private Boolean accountNonExpired;
    private Boolean accountNonLocked;
    private Boolean credentialsNonExpired;
    private Boolean enabled;

    @Column(name = "created_at", nullable = false, updatable = false)
    private LocalDateTime createdAt;


    @Column(name = "updated_at")
    private LocalDateTime updatedAt;


    @PrePersist
    public void prePersist() {
        createdAt = LocalDateTime.now();
    }

    @PreUpdate
    public void preUpdate() {
        updatedAt = LocalDateTime.now();
    }

    public List<String> getRoles() {

        if(role == null){
            return List.of();
        }

        return List.of(role.getName());
    }

    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {

        if(role == null){
            return List.of();
        }

        List<GrantedAuthority> roleAuthority =
                List.of(new SimpleGrantedAuthority(role.getName()));

        if(role.getPermissions() == null){
            return roleAuthority;
        }

        List<GrantedAuthority> permissionAuthorities =
                role.getPermissions()
                        .stream()
                        .map(Permission::getName)
                        .map(SimpleGrantedAuthority::new)
                        .collect(Collectors.toList());

        return Stream.concat(
                roleAuthority.stream(),
                permissionAuthorities.stream()
        ).collect(Collectors.toList());
    }

    @Override
    public String getUsername() {
        return email;
    }

    @Override
    public boolean isAccountNonExpired() {
        return Boolean.TRUE.equals(accountNonExpired);
    }

    @Override
    public boolean isAccountNonLocked() {
        return Boolean.TRUE.equals(accountNonLocked);
    }

    @Override
    public boolean isCredentialsNonExpired() {
        return Boolean.TRUE.equals(credentialsNonExpired);
    }

    @Override
    public boolean isEnabled() {
        return Boolean.TRUE.equals(enabled);
    }
}