package school.trustswift3.Repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import school.trustswift3.Entity.Parcel;
import school.trustswift3.Entity.Parcel.Status;
import java.util.List;
import java.util.Optional;

public interface ParcelRepository extends JpaRepository<Parcel, Long> {
    Optional<Parcel> findByTrackingNumber(String trackingNumber);
    List<Parcel> findByStatus(Status status);
    List<Parcel> findBySenderId(Long senderId);
    List<Parcel> findByReceiverId(Long receiverId);

    @Query("SELECT p FROM Parcel p WHERE p.weight BETWEEN :minWeight AND :maxWeight")
    List<Parcel> findParcelsByWeightRange(@Param("minWeight") Double minWeight,
                                          @Param("maxWeight") Double maxWeight);

    boolean existsByTrackingNumber(String trackingNumber);
}