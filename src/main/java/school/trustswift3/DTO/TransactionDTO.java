package school.trustswift3.DTO;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import org.hibernate.resource.transaction.spi.TransactionStatus;
import school.trustswift3.Entity.Transaction;

public class TransactionDTO {
    private Long id;
    private String reference;
    private Transaction.PaymentMethod method;
    private Double amount;
    private TransactionStatus status;

    // Nested DTO for processing
    public static class ProcessRequest {
        @NotNull
        private Long parcelId;
        @NotNull
        private Transaction.PaymentMethod method;
        @Positive
        private Double amount;
        private CreditCardDTO cardDetails;
        // getters/setters
    }

    // getters/setters for main TransactionDTO
}