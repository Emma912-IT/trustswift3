package school.trustswift3.ServiceImpl;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import school.trustswift3.Entity.LocationHistory;
import school.trustswift3.Repositories.LocationHistoryRepository;
import school.trustswift3.Repositories.ParcelRepository;
import school.trustswift3.Service.LocationHistoryService;
import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class LocationHistoryServiceImpl implements LocationHistoryService {

    private final LocationHistoryRepository locationHistoryRepository;
    private final ParcelRepository parcelRepository;

    @Override
    @Transactional
    public LocationHistory recordLocation(LocationHistory location) {
        if (!parcelRepository.existsById(location.getParcel().getId())) {
            throw new ParcelNotFoundException(location.getParcel().getId());
        }
        location.setTimestamp(LocalDateTime.now());
        return locationHistoryRepository.save(location);
    }

    @Override
    public List<LocationHistory> getLocationHistoryByParcel(Long parcelId) {
        if (!parcelRepository.existsById(parcelId)) {
            throw new ParcelNotFoundException(parcelId);
        }
        return locationHistoryRepository.findByParcelIdOrderByTimestampDesc(parcelId);
    }

    @Override
    public LocationHistory getCurrentLocation(Long parcelId) {
        return locationHistoryRepository.findTopByParcelIdOrderByTimestampDesc(parcelId)
                .orElseThrow(() -> new ParcelNotFoundException(parcelId));
    }

    @Override
    public List<LocationHistory> getLocationsWithinTimeframe(Long parcelId, String start, String end) {
        // Implement date parsing and query logic
        throw new UnsupportedOperationException("Timeframe filtering not yet implemented");
    }

    @Override
    @Transactional
    public LocationHistory updateLocationAddress(Long locationId, String newAddress) {
        return locationHistoryRepository.findById(locationId)
                .map(location -> {
                    location.setAddress(newAddress);
                    return locationHistoryRepository.save(location);
                })
                .orElseThrow(() -> new LocationNotFoundException(locationId));
    }
}