package school.trustswift3.Entity;

import jakarta.persistence.*;
import lombok.*;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "users", indexes = {
        @Index(name = "idx_user_email", columnList = "email", unique = true),
        @Index(name = "idx_user_phone", columnList = "phone", unique = true),
        @Index(name = "idx_user_role", columnList = "role")
})
@Getter @Setter
@NoArgsConstructor @AllArgsConstructor
@Builder
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String name;

    @Column(nullable = false, unique = true)
    private String email;

    @Column(nullable = false)
    private String password;

    @Column(unique = true)
    private String phone;

    @Embedded
    private Address address;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    @Builder.Default
    private Role role = Role.CUSTOMER;

    // Bidirectional relationship with Parcel (Sender side)
    @OneToMany(mappedBy = "sender", cascade = {CascadeType.PERSIST, CascadeType.MERGE}, orphanRemoval = false)
    @Builder.Default
    private List<Parcel> sentParcels = new ArrayList<>();

    // Bidirectional relationship with Parcel (Receiver side)
    @OneToMany(mappedBy = "receiver", cascade = {CascadeType.PERSIST, CascadeType.MERGE}, orphanRemoval = false)
    @Builder.Default
    private List<Parcel> receivedParcels = new ArrayList<>();

    @OneToMany(mappedBy = "driver", cascade = CascadeType.ALL)
    @Builder.Default
    private List<Delivery> deliveries = new ArrayList<>();

    @CreatedDate
    @Column(name = "created_at", updatable = false)
    private LocalDateTime createdAt;

    @LastModifiedDate
    @Column(name = "updated_at")
    private LocalDateTime updatedAt;

    // Driver-specific fields (nullable for non-drivers)
    private String driverLicense;
    private String vehicleType;

    public enum Role {
        CUSTOMER, DRIVER, ADMIN
    }

    @Embeddable
    @Getter @Setter
    @NoArgsConstructor @AllArgsConstructor
    public static class Address {
        private String street;
        private String city;
        private String state;
        private String postalCode;
        private String country;
    }

    // Relationship management methods
    public void addSentParcel(Parcel parcel) {
        sentParcels.add(parcel);
        parcel.setSender(this);
    }

    public void removeSentParcel(Parcel parcel) {
        sentParcels.remove(parcel);
        parcel.setSender(null);
    }

    public void addReceivedParcel(Parcel parcel) {
        receivedParcels.add(parcel);
        parcel.setReceiver(this);
    }

    public void removeReceivedParcel(Parcel parcel) {
        receivedParcels.remove(parcel);
        parcel.setReceiver(null);
    }
}