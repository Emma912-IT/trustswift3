package school.trustswift3.DTO;

import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;

import java.util.List;

public class ParcelDTO {
    private Long id;
    private String trackingNumber;
    private UserDTO sender;
    private UserDTO recipient;
    private List<ProductDTO> products;
    private DeliveryDTO delivery;
    private TransactionDTO transaction;
    private ParcelStatus status;

    // Nested DTO for creation
    public static class CreateRequest {
        @NotNull
        private Long senderId;
        @NotNull
        private Long recipientId;
        @NotEmpty
        private List<ProductDTO.CreateRequest> products;
        // getters/setters
    }

    // getters/setters for main ParcelDTO
}