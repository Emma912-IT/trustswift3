package school.trustswift3.Entity;

import jakarta.persistence.*;
import lombok.*;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedDate;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "parcels", indexes = {
        @Index(name = "idx_parcel_tracking", columnList = "tracking_number", unique = true),
        @Index(name = "idx_parcel_status", columnList = "status"),
        @Index(name = "idx_parcel_sender", columnList = "sender_id"),
        @Index(name = "idx_parcel_receiver", columnList = "receiver_id"),
        @Index(name = "idx_parcel_created", columnList = "created_at")
})
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Parcel {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "tracking_number", nullable = false, unique = true)
    private String trackingNumber;

    private String description;

    @Column(nullable = false, precision = 10, scale = 2)
    private BigDecimal weight; // in kg

    private String dimensions; // e.g., "30x20x10 cm"

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    @Builder.Default
    private Status status = Status.PENDING;

    // Bidirectional relationship with User (Sender)
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "sender_id", nullable = false)
    private User sender;

    // Bidirectional relationship with User (Receiver)
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "receiver_id", nullable = false)
    private User receiver;

    // Bidirectional relationship with Delivery
    @OneToOne(mappedBy = "parcel", cascade = CascadeType.ALL, orphanRemoval = true)
    private Delivery delivery;

    // Bidirectional relationship with Transaction
    @OneToOne(mappedBy = "parcel", cascade = CascadeType.ALL, orphanRemoval = true)
    private Transaction transaction;

    // One-to-Many relationship with LocationHistory
    @OneToMany(mappedBy = "parcel", cascade = CascadeType.ALL, orphanRemoval = true)
    @Builder.Default
    private List<LocationHistory> locationHistory = new ArrayList<>();

    @CreatedDate
    @Column(name = "created_at", updatable = false)
    private LocalDateTime createdAt;

    @LastModifiedDate
    @Column(name = "updated_at")
    private LocalDateTime updatedAt;

    @Embedded
    @AttributeOverrides({
            @AttributeOverride(name = "street", column = @Column(name = "delivery_street")),
            @AttributeOverride(name = "city", column = @Column(name = "delivery_city")),
            @AttributeOverride(name = "postalCode", column = @Column(name = "delivery_postal_code"))
    })
    private DeliveryAddress deliveryAddress;

    // Relationship management methods
    public void setSender(User sender) {
        if (this.sender != null) {
            this.sender.getSentParcels().remove(this);
        }
        this.sender = sender;
        if (sender != null && !sender.getSentParcels().contains(this)) {
            sender.getSentParcels().add(this);
        }
    }

    public void setReceiver(User receiver) {
        if (this.receiver != null) {
            this.receiver.getReceivedParcels().remove(this);
        }
        this.receiver = receiver;
        if (receiver != null && !receiver.getReceivedParcels().contains(this)) {
            receiver.getReceivedParcels().add(this);
        }
    }

    public void assignDelivery(Delivery delivery) {
        this.delivery = delivery;
        if (delivery != null) {
            delivery.setParcel(this);
        }
    }

    public void assignTransaction(Transaction transaction) {
        this.transaction = transaction;
        if (transaction != null) {
            transaction.setParcel(this);
        }
    }

    public void addLocationHistory(LocationHistory location) {
        locationHistory.add(location);
        location.setParcel(this);
    }

    public void removeLocationHistory(LocationHistory location) {
        locationHistory.remove(location);
        location.setParcel(null);
    }

    public enum Status {
        PENDING, PROCESSING, IN_TRANSIT, DELIVERED, CANCELLED, RETURNED
    }

    @Embeddable
    @Getter @Setter
    @NoArgsConstructor @AllArgsConstructor
    public static class DeliveryAddress {
        private String street;
        private String city;
        private String state;
        private String postalCode;
        private String country;
    }

    // Business logic methods
    public boolean isDeliverable() {
        return status != Status.CANCELLED && status != Status.RETURNED;
    }

    public void markAsDelivered() {
        this.status = Status.DELIVERED;
        if (delivery != null) {
            delivery.setActualDeliveryTime(LocalDateTime.now());
        }
    }
}