package school.trustswift3.Repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import school.trustswift3.Entity.LocationHistory;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

public interface LocationHistoryRepository extends JpaRepository<LocationHistory, Long> {
    List<LocationHistory> findByParcelIdOrderByTimestampDesc(Long parcelId);
    Optional<LocationHistory> findTopByParcelIdOrderByTimestampDesc(Long parcelId);

    @Query("SELECT lh FROM LocationHistory lh " +
            "WHERE lh.parcel.id = :parcelId " +
            "AND lh.timestamp BETWEEN :start AND :end " +
            "ORDER BY lh.timestamp DESC")
    List<LocationHistory> findByParcelAndTimestampBetween(
            @Param("parcelId") Long parcelId,
            @Param("start") LocalDateTime start,
            @Param("end") LocalDateTime end);
}