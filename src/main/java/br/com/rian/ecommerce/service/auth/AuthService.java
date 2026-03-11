package br.com.rian.ecommerce.service.auth;

import br.com.rian.ecommerce.dto.role.RoleResponseDTO;
import br.com.rian.ecommerce.dto.security.LoginRequestDTO;
import br.com.rian.ecommerce.dto.security.TokenDTO;
import br.com.rian.ecommerce.dto.user.UserResponseDTO;
import br.com.rian.ecommerce.exception.ResourceNotFoundException;
import br.com.rian.ecommerce.model.role.Role;
import br.com.rian.ecommerce.model.user.User;
import br.com.rian.ecommerce.repository.RoleRepository;
import br.com.rian.ecommerce.repository.UserRepository;
import br.com.rian.ecommerce.security.jwt.JwtTokenProvider;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.*;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final AuthenticationManager authenticationManager;
    private final JwtTokenProvider tokenProvider;
    private final UserRepository userRepository;
    private final RoleRepository roleRepository;
    private final PasswordEncoder passwordEncoder;

    public TokenDTO login(LoginRequestDTO request){

        Authentication authentication =
                authenticationManager.authenticate(
                        new UsernamePasswordAuthenticationToken(
                                request.getEmail(),
                                request.getPassword()
                        )
                );

        User user = (User) authentication.getPrincipal();

        List<String> roles = List.of(user.getRole().getName());

        return tokenProvider.createAccessToken(
                user.getUsername(),
                roles
        );
    }

    public TokenDTO refreshToken(String refreshToken){
        return tokenProvider.refreshToken(refreshToken);
    }

    public UserResponseDTO registerUser(String name, String email, String password){

        if(userRepository.findByEmail(email).isPresent()){
            throw new RuntimeException("Email já registrado");
        }

        Role role = roleRepository.findByName("ROLE_USER")
                .orElseThrow(() -> new ResourceNotFoundException("Role padrão não encontrada"));

        User user = User.builder()
                .name(name)
                .email(email)
                .password(passwordEncoder.encode(password))
                .role(role)
                .accountNonExpired(true)
                .accountNonLocked(true)
                .credentialsNonExpired(true)
                .enabled(true)
                .build();

        user = userRepository.save(user);

        return convertToDTO(user);
    }

    public UserResponseDTO createUser(String name, String email, String password, Long roleId){

        if(userRepository.findByEmail(email).isPresent()){
            throw new RuntimeException("Email já existe");
        }

        Role role = roleRepository.findById(roleId)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Role não encontrada"));

        User user = User.builder()
                .name(name)
                .email(email)
                .password(passwordEncoder.encode(password))
                .role(role)
                .accountNonExpired(true)
                .accountNonLocked(true)
                .credentialsNonExpired(true)
                .enabled(true)
                .build();

        user = userRepository.save(user);

        return convertToDTO(user);
    }

    public UserResponseDTO getCurrentUser(String email){

        User user = userRepository.findByEmail(email)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Usuário não encontrado"));

        return convertToDTO(user);
    }

    public UserResponseDTO findByEmail(String email){

        User user = userRepository.findByEmail(email)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Usuário não encontrado"));

        return convertToDTO(user);
    }

    public UserResponseDTO findUserById(Long id){

        User user = userRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Usuário não encontrado"));

        return convertToDTO(user);
    }

    public List<UserResponseDTO> findAllUsers(){

        return userRepository.findAll()
                .stream()
                .map(this::convertToDTO)
                .toList();
    }

    public UserResponseDTO updateUser(Long id, String name, String email, Long roleId){

        User user = userRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Usuário não encontrado"));

        Role role = roleRepository.findById(roleId)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Role não encontrada"));

        user.setName(name);
        user.setEmail(email);
        user.setRole(role);

        user = userRepository.save(user);

        return convertToDTO(user);
    }

    public void changePassword(String email, String newPassword){

        User user = userRepository.findByEmail(email)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Usuário não encontrado"));

        user.setPassword(passwordEncoder.encode(newPassword));

        userRepository.save(user);
    }

    public void enableUser(Long userId){

        User user = userRepository.findById(userId)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Usuário não encontrado"));

        user.setEnabled(true);

        userRepository.save(user);
    }

    public void disableUser(Long userId){

        User user = userRepository.findById(userId)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Usuário não encontrado"));

        user.setEnabled(false);

        userRepository.save(user);
    }

    public void deleteUser(Long id){

        User user = userRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Usuário não encontrado"));

        userRepository.delete(user);
    }

    public void logout(String email){
        findByEmail(email);
    }

    private UserResponseDTO convertToDTO(User user){

        return UserResponseDTO.builder()
                .id(user.getId())
                .name(user.getName())
                .email(user.getEmail())
                .createdAt(user.getCreatedAt())
                .role(
                        RoleResponseDTO.builder()
                                .id(user.getRole().getId())
                                .name(user.getRole().getName())
                                .build()
                )
                .build();
    }
}