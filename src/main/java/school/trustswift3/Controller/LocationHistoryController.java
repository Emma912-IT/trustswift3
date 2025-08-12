package school.trustswift3.Controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/locations")
public class LocationHistoryController<LocationHistoryResponse> {

    private final LocationService locationService;

    public LocationHistoryController(LocationService locationService) {
        this.locationService = locationService;
    }

    // Get Location History for Parcel
    @GetMapping("/parcel/{parcelId}")
    public ResponseEntity<List<LocationHistoryResponse>> getParcelLocationHistory(
            @PathVariable Long parcelId) {
        List<LocationHistoryResponse> history = locationService.getLocationHistoryForParcel(parcelId);
        return ResponseEntity.ok(history);
    }

    // Get Current Location for Parcel
    @GetMapping("/parcel/{parcelId}/current")
    public ResponseEntity<LocationHistoryResponse> getCurrentLocation(
            @PathVariable Long parcelId) {
        LocationHistoryResponse location = locationService.getCurrentLocation(parcelId);
        return ResponseEntity.ok(location);
    }

    // Get Location History for Delivery
    @GetMapping("/delivery/{deliveryId}")
    public ResponseEntity<List<LocationHistoryResponse>> getDeliveryLocationHistory(
            @PathVariable Long deliveryId) {
        List<LocationHistoryResponse> history = locationService.getLocationHistoryForDelivery(deliveryId);
        return ResponseEntity.ok(history);
    }
}