package school.trustswift3.Repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import school.trustswift3.Entity.Delivery;
import school.trustswift3.Entity.Delivery.Status;
import java.util.List;
import java.util.Optional;

public interface DeliveryRepository extends JpaRepository<Delivery, Long> {
    Optional<Delivery> findByParcelId(Long parcelId);
    List<Delivery> findByStatus(Status status);
    List<Delivery> findByDriverId(Long driverId);

    @Query("SELECT d FROM Delivery d WHERE d.status = 'ASSIGNED' ORDER BY d.createdAt ASC")
    List<Delivery> findPendingDeliveries();

    boolean existsByParcelId(Long parcelId);
}