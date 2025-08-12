package school.trustswift3.Service;

import jakarta.validation.Valid;
import school.trustswift3.Entity.Delivery;
import school.trustswift3.Entity.Delivery.Status;
import java.util.List;

public interface DeliveryService<DeliveryStatus> {
    Delivery createDelivery(Delivery delivery);
    Delivery updateDelivery(Long id, Delivery delivery);
    Delivery getDeliveryById(Long id);
    Delivery getDeliveryByParcelId(Long parcelId);
    List<Delivery> getAllDeliveries();
    List<Delivery> getDeliveriesByStatus(Status status);
    List<Delivery> getDeliveriesByDriver(Long driverId) throws Throwable;
    Delivery updateDeliveryStatus(Long id, Status status);
    Delivery recordDeliveryProof(Long deliveryId, String signature, String photoUrl, String notes);
    Delivery assignDriverToDelivery(Long deliveryId, Long driverId);
    List<Delivery> getPendingDeliveries();

    <LocationHistoryResponse, LocationUpdateDTO> LocationHistoryResponse addLocationUpdate(Long deliveryId, LocationUpdateDTO locationDTO);

    <DeliveryDetailResponse> DeliveryDetailResponse getDeliveryDetails(Long deliveryId);

    <DeliveryResponse> List<DeliveryResponse> getDriverDeliveries(Long driverId, DeliveryStatus status);
}