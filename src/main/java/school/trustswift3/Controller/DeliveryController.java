package school.trustswift3.Controller;

import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import school.trustswift3.Entity.Delivery;
import school.trustswift3.Service.DeliveryService;

import java.util.List;

@RestController
@RequestMapping("/api/deliveries")
public class DeliveryController<DeliveryResponse, DeliveryAssignmentDTO, DeliveryStatusUpdateDTO, LocationHistoryResponse, LocationUpdateDTO, DeliveryDetailResponse, DeliveryStatus> {

    private final DeliveryService deliveryService;

    public DeliveryController(DeliveryService deliveryService) {
        this.deliveryService = deliveryService;
    }

    // Assign Delivery
    @PostMapping
    public ResponseEntity<DeliveryResponse> createDelivery(
            @Valid @RequestBody DeliveryAssignmentDTO assignmentDTO) {
        DeliveryResponse delivery = (DeliveryResponse) deliveryService.createDelivery((Delivery) assignmentDTO);
        return ResponseEntity.status(HttpStatus.CREATED).body(delivery);
    }

    // Update Delivery Status
    @PatchMapping("/{deliveryId}/status")
    public ResponseEntity<DeliveryResponse> updateDeliveryStatus(
            @PathVariable Long deliveryId,
            @Valid @RequestBody DeliveryStatusUpdateDTO statusDTO) {
        DeliveryResponse delivery = (DeliveryResponse) deliveryService.updateDeliveryStatus(deliveryId, (Delivery.Status) statusDTO);
        return ResponseEntity.ok(delivery);
    }

    // Add Location Update
    @PostMapping("/{deliveryId}/locations")
    public ResponseEntity<LocationHistoryResponse> addLocationUpdate(
            @PathVariable Long deliveryId,
            @Valid @RequestBody LocationUpdateDTO locationDTO) {
        LocationHistoryResponse location = (LocationHistoryResponse) deliveryService.addLocationUpdate(deliveryId, locationDTO);
        return ResponseEntity.status(HttpStatus.CREATED).body(location);
    }

    // Get Delivery Details
    @GetMapping("/{deliveryId}")
    public ResponseEntity<DeliveryDetailResponse> getDeliveryDetails(
            @PathVariable Long deliveryId) {
        DeliveryDetailResponse delivery = (DeliveryDetailResponse) deliveryService.getDeliveryDetails(deliveryId);
        return ResponseEntity.ok(delivery);
    }

    // Get Deliveries by Driver
    @GetMapping("/driver/{driverId}")
    public ResponseEntity getDriverDeliveries(
            @PathVariable Long driverId,
            @RequestParam(required = false) DeliveryStatus status) {
        List deliveries = deliveryService.getDriverDeliveries(driverId, status);
        return ResponseEntity.ok(deliveries);
    }
}