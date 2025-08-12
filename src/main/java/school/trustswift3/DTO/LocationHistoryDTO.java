package school.trustswift3.DTO;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.time.LocalDateTime;

public class LocationHistoryDTO {
    private Long id;
    private Double latitude;
    private Double longitude;
    private String address;
    private LocalDateTime timestamp;

    // Nested DTO for updates
    public static class UpdateRequest {
        @NotNull
        private Double latitude;
        @NotNull
        private Double longitude;
        @NotBlank
        private String address;
        // getters/setters
    }

    // getters/setters for main LocationHistoryDTO
}