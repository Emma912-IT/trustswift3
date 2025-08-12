package school.trustswift3.Controller;

import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import school.trustswift3.Entity.User;
import school.trustswift3.Service.UserService;
import java.util.List;

@RestController
@RequestMapping("/api/users")
public class UserController<ParcelStatus, UserResponse, UserUpdateDTO, AuthResponse, LoginRequest, UserRegistrationDTO> {

    private final UserService userService;
    private final AuthService authService;

    public <AuthService> UserController(UserService userService, @Qualifier("entityManagerFactory") AuthService authService) {
        this.userService = userService;
        this.authService = (AuthService) authService;
    }

    // User Registration
    @PostMapping("/register")
    public <UserResponse> ResponseEntity<UserResponse> registerUser(
            @Valid @RequestBody UserRegistrationDTO registrationDTO) {
        UserResponse user = (UserResponse) userService.registerUser(registrationDTO);
        return ResponseEntity.status(HttpStatus.CREATED).body(user);
    }

    // User Login
    @PostMapping("/login")
    public ResponseEntity<AuthResponse> loginUser(
            @Valid @RequestBody LoginRequest loginRequest) {
        AuthResponse response = authService.authenticate(loginRequest);
        return ResponseEntity.ok(response);
    }

    // Get User Details
    @GetMapping("/{userId}")
    public ResponseEntity<UserResponse> getUserById(
            @PathVariable Long userId) {
        UserResponse user = (UserResponse) userService.getUserById(userId);
        return ResponseEntity.ok(user);
    }

    // Update User
    @PutMapping("/{userId}")
    public ResponseEntity<UserResponse> updateUser(
            @PathVariable Long userId,
            @Valid @RequestBody UserUpdateDTO updateDTO) {
        UserResponse updatedUser = (UserResponse) userService.updateUser(userId, (User) updateDTO);
        return ResponseEntity.ok(updatedUser);
    }

    // Get User's Parcels
    @GetMapping("/{userId}/parcels")
    public ResponseEntity getUserParcels(
            @PathVariable Long userId,
            @RequestParam(required = false) ParcelStatus status) {
        List parcels = userService.getUserParcels(userId, status);
        return ResponseEntity.ok(parcels);
    }
}