package school.trustswift3.Entity;

import jakarta.persistence.*;
import lombok.*;
import org.springframework.data.annotation.CreatedDate;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "transactions", indexes = {
        @Index(name = "idx_transaction_parcel", columnList = "parcel_id"),
        @Index(name = "idx_transaction_status", columnList = "status"),
        @Index(name = "idx_transaction_created", columnList = "created_at")
})
@Getter @Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Transaction {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "parcel_id", nullable = false, unique = true)
    private Parcel parcel;

    @Column(nullable = false, precision = 12, scale = 2)
    private BigDecimal amount;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    @Builder.Default
    private PaymentMethod paymentMethod = PaymentMethod.CARD;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    @Builder.Default
    private Status status = Status.PENDING;

    @Column(unique = true)
    private String transactionReference;

    @CreatedDate
    @Column(name = "created_at", updatable = false)
    private LocalDateTime createdAt;

    @Column(name = "processed_at")
    private LocalDateTime processedAt;

    // Relationship synchronization method
    public void linkToParcel(Parcel parcel) {
        this.parcel = parcel;
        if (parcel != null && parcel.getTransaction() != this) {
            parcel.setTransaction(this);
        }
    }

    public enum PaymentMethod {
        CASH, CARD, BANK_TRANSFER, MOBILE_MONEY, CRYPTO
    }

    public enum Status {
        PENDING, COMPLETED, FAILED, REFUNDED, PARTIALLY_REFUNDED
    }

    // Business logic methods
    public boolean isSuccessful() {
        return status == Status.COMPLETED;
    }

    public void markAsCompleted() {
        this.status = Status.COMPLETED;
        this.processedAt = LocalDateTime.now();
    }
}