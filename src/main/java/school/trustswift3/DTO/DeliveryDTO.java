package school.trustswift3.DTO;

import jakarta.validation.constraints.Future;
import jakarta.validation.constraints.NotNull;
import java.time.LocalDateTime;
import java.util.List;

public class DeliveryDTO {
    private Long id;
    private UserDTO driver;
    private ParcelDTO parcel;
    private DeliveryStatus status;
    private List<LocationHistoryDTO> locationHistory;

    // Nested DTO for assignment
    public static class AssignRequest {
        @NotNull
        private Long parcelId;
        @NotNull
        private Long driverId;
        @Future
        private LocalDateTime estimatedDelivery;
        // getters/setters
    }

    // getters/setters for main DeliveryDTO
}