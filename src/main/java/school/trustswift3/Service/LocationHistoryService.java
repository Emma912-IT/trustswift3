package school.trustswift3.Service;

import school.trustswift3.Entity.LocationHistory;
import java.util.List;

public interface LocationHistoryService {
    LocationHistory recordLocation(LocationHistory location);
    List<LocationHistory> getLocationHistoryByParcel(Long parcelId);
    LocationHistory getCurrentLocation(Long parcelId);
    List<LocationHistory> getLocationsWithinTimeframe(Long parcelId, String start, String end);
    LocationHistory updateLocationAddress(Long locationId, String newAddress);
}