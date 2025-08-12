 package school.trustswift3.Entity;

import jakarta.persistence.*;
import lombok.*;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedDate;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "deliveries", indexes = {
        @Index(name = "idx_delivery_parcel", columnList = "parcel_id", unique = true),
        @Index(name = "idx_delivery_status", columnList = "status"),
        @Index(name = "idx_delivery_driver", columnList = "driver_id"),
        @Index(name = "idx_delivery_created", columnList = "created_at")
})
@Getter @Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Delivery {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Bidirectional one-to-one with Parcel
    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "parcel_id", nullable = false, unique = true)
    private Parcel parcel;

    // Bidirectional many-to-one with Driver (User)
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "driver_id", nullable = false)
    private User driver;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    @Builder.Default
    private Status status = Status.ASSIGNED;

    private LocalDateTime estimatedDeliveryTime;
    private LocalDateTime actualDeliveryTime;

    @Column(precision = 10, scale = 2)
    private BigDecimal deliveryFee;

    private String deliveryNotes;

    @CreatedDate
    @Column(name = "created_at", updatable = false)
    private LocalDateTime createdAt;

    @LastModifiedDate
    @Column(name = "updated_at")
    private LocalDateTime updatedAt;

    // Relationship synchronization methods
    public void assignToParcel(Parcel parcel) {
        this.parcel = parcel;
        if (parcel != null && parcel.getDelivery() != this) {
            parcel.setDelivery(this);
        }
    }

    public void assignDriver(User driver) {
        if (this.driver != null) {
            this.driver.getDeliveries().remove(this);
        }
        this.driver = driver;
        if (driver != null && !driver.getDeliveries().contains(this)) {
            driver.getDeliveries().add(this);
        }
    }

    public void setNotes(String notes) {

    }

    public void setRecipientSignature(String signature) {

    }

    public enum Status {
        ASSIGNED, PICKED_UP, IN_TRANSIT, DELIVERED, FAILED, RETURNED
    }

    // Business logic methods
    public boolean isInProgress() {
        return status == Status.PICKED_UP || status == Status.IN_TRANSIT;
    }

    public void markAsPickedUp() {
        this.status = Status.PICKED_UP;
        this.updatedAt = LocalDateTime.now();
    }

    public void markAsDelivered() {
        this.status = Status.DELIVERED;
        this.actualDeliveryTime = LocalDateTime.now();
        this.updatedAt = LocalDateTime.now();
    }

    // Embedded class for delivery proof
    @Embeddable
    @Getter @Setter
    @NoArgsConstructor @AllArgsConstructor
    public static class DeliveryProof {
        private String recipientSignature;
        private String deliveryPhotoUrl;
        private String notes;
    }

    @Embedded
    private DeliveryProof deliveryProof;
}