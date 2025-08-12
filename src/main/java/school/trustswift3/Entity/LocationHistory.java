package school.trustswift3.Entity;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "location_history")
@Getter @Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class LocationHistory {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "parcel_id", nullable = false)
    private Parcel parcel;

    @Column(nullable = false)
    private Double latitude;

    @Column(nullable = false)
    private Double longitude;

    private String address;

    @Column(nullable = false)
    private LocalDateTime timestamp;

    // Relationship synchronization method
    public void setParcel(Parcel parcel) {
        this.parcel = parcel;
        if (parcel != null && !parcel.getLocationHistory().contains(this)) {
            parcel.getLocationHistory().add(this);
        }
    }
}
