package school.trustswift3.DTO;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;

public class ProductDTO {
    private Long id;
    private String name;
    private String description;
    private Double weight;
    private Double value;

    // Nested DTO for creation
    public static class CreateRequest {
        @NotBlank
        private String name;
        @NotBlank
        private String description;
        @Positive
        private Double weight;
        // getters/setters
    }

    // getters/setters for main ProductDTO
}