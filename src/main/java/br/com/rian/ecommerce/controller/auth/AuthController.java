package br.com.rian.ecommerce.controller.auth;

import br.com.rian.ecommerce.dto.security.CreateUserRequestDTO;
import br.com.rian.ecommerce.dto.security.LoginRequestDTO;
import br.com.rian.ecommerce.dto.security.TokenDTO;
import br.com.rian.ecommerce.dto.user.UserResponseDTO;
import br.com.rian.ecommerce.service.auth.AuthService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthService authService;

    @PostMapping("/signin")
    public ResponseEntity<TokenDTO> signin(@RequestBody LoginRequestDTO request){

        TokenDTO token = authService.login(request);

        return ResponseEntity.ok(token);
    }

    @PostMapping("/signup")
    public ResponseEntity<UserResponseDTO> signup(@RequestBody CreateUserRequestDTO request){

        UserResponseDTO user = authService.registerUser(
                request.getName(),
                request.getEmail(),
                request.getPassword()
        );

        return ResponseEntity.ok(user);
    }

    @PostMapping
    public ResponseEntity<UserResponseDTO> singup(@RequestBody CreateUserRequestDTO requestDTO){
        UserResponseDTO user = authService.registerUser(
                requestDTO.getName(),
                requestDTO.getEmail(),
                requestDTO.getPassword()
        );
        return ResponseEntity.ok(user);
    }


    @PutMapping("/refresh")
    public ResponseEntity<TokenDTO> refresh(@RequestHeader("Authorization") String refreshToken){

        TokenDTO token = authService.refreshToken(refreshToken);

        return ResponseEntity.ok(token);
    }

    @GetMapping("/me")
    public ResponseEntity<UserResponseDTO> me(Authentication authentication){

        String email = authentication.getName();

        UserResponseDTO user = authService.getCurrentUser(email);

        return ResponseEntity.ok(user);
    }

    @GetMapping("/users")
    @PreAuthorize("hasAuthority('VIEW_USERS')")
    public ResponseEntity<List<UserResponseDTO>> users(){

        List<UserResponseDTO> users = authService.findAllUsers();

        return ResponseEntity.ok(users);
    }

    @GetMapping("/users/{id}")
    @PreAuthorize("hasAuthority('VIEW_USERS')")
    public ResponseEntity<UserResponseDTO> getUserById(@PathVariable Long id){

        UserResponseDTO user = authService.findUserById(id);

        return ResponseEntity.ok(user);
    }

    @PostMapping("/users")
    @PreAuthorize("hasAuthority('CREATE_USER')")
    public ResponseEntity<UserResponseDTO> createUser(
            @RequestBody CreateUserRequestDTO request){

        UserResponseDTO user = authService.createUser(
                request.getName(),
                request.getEmail(),
                request.getPassword(),
                request.getRoleId()
        );

        return ResponseEntity.ok(user);
    }

    @PutMapping("/users/{id}")
    @PreAuthorize("hasAuthority('UPDATE_USER')")
    public ResponseEntity<UserResponseDTO> updateUser(
            @PathVariable Long id,
            @RequestBody CreateUserRequestDTO request){

        UserResponseDTO user = authService.updateUser(
                id,
                request.getName(),
                request.getEmail(),
                request.getRoleId()
        );

        return ResponseEntity.ok(user);
    }

    @PutMapping("/change-password")
    public ResponseEntity<Void> changePassword(
            Authentication authentication,
            @RequestParam String newPassword){

        String email = authentication.getName();

        authService.changePassword(email, newPassword);

        return ResponseEntity.ok().build();
    }

    @PutMapping("/users/{id}/disable")
    @PreAuthorize("hasAuthority('UPDATE_USER')")
    public ResponseEntity<Void> disableUser(@PathVariable Long id){

        authService.disableUser(id);

        return ResponseEntity.ok().build();
    }

    @PutMapping("/users/{id}/enable")
    @PreAuthorize("hasAuthority('UPDATE_USER')")
    public ResponseEntity<Void> enableUser(@PathVariable Long id){

        authService.enableUser(id);

        return ResponseEntity.ok().build();
    }

    @DeleteMapping("/users/{id}")
    @PreAuthorize("hasAuthority('DELETE_USER')")
    public ResponseEntity<Void> deleteUser(@PathVariable Long id){

        authService.deleteUser(id);

        return ResponseEntity.ok().build();
    }
}