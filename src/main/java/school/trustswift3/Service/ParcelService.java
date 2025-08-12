package school.trustswift3.Service;

import jakarta.validation.Valid;
import school.trustswift3.Entity.Parcel;
import school.trustswift3.Entity.Parcel.Status;
import java.util.List;

public interface ParcelService {
    Parcel createParcel(Parcel parcel);
    Parcel updateParcel(Long id, Parcel parcel);
    Parcel getParcelById(Long id);
    Parcel getParcelByTrackingNumber(String trackingNumber);
    List<Parcel> getAllParcels();
    List<Parcel> getParcelsByStatus(Status status);
    void deleteParcel(Long id) throws Throwable;

    Parcel updateParcelStatus(Long id, ch.qos.logback.core.status.Status status);

    Parcel updateParcelStatus(Long id, Status status);
    List<Parcel> getParcelsBySender(Long senderId);
    List<Parcel> getParcelsByReceiver(Long receiverId);
    Parcel assignDeliveryToParcel(Long parcelId, Long deliveryId);

    <ParcelDetailResponse> ParcelDetailResponse getParcelDetails(Long parcelId);

    <LocationHistoryResponse> List<LocationHistoryResponse> getLocationHistory(Long parcelId);

    <ProductResponse, ProductDTO> ProductResponse addProductToParcel(Long parcelId, ProductDTO productDTO);
}