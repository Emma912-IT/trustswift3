package school.trustswift3.DTO;

import jakarta.validation.constraints.NotNull;

public class StatusUpdateDTO {
    @NotNull
    private Long entityId; // Could be parcel, delivery, etc.
    @NotNull
    private String newStatus;
    private String notes;

    // getters/setters
}