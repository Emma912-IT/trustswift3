package school.trustswift3.DTO;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import java.time.LocalDateTime;

public class UserDTO {
    private Long id;
    private String firstName;
    private String lastName;
    private String email;
    private String phoneNumber;
    private String address;
    private UserRole role;

    // Nested DTO for authentication
    public static class AuthRequest {
        @NotBlank
        @Email
        private String email;
        @NotBlank @Size(min = 8)
        private String password;
        // getters/setters
    }

    public static class AuthResponse {
        private String token;
        private UserDTO user;
        private LocalDateTime expiresAt;
        // getters/setters
    }

    // getters/setters for main UserDTO
}