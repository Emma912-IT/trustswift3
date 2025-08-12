package school.trustswift3.ServiceImpl;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import school.trustswift3.Entity.Delivery;
import school.trustswift3.Entity.Delivery.Status;
import school.trustswift3.Entity.User;
import school.trustswift3.Repositories.DeliveryRepository;
import school.trustswift3.Repositories.ParcelRepository;
import school.trustswift3.Repositories.UserRepository;
import school.trustswift3.Service.DeliveryService;
import java.util.List;

@Service
@RequiredArgsConstructor
public class DeliveryServiceImpl implements DeliveryService {

    private final DeliveryRepository deliveryRepository;
    private final ParcelRepository parcelRepository;
    private final UserRepository userRepository;

    @Override
    @Transactional
    public Delivery createDelivery(Delivery delivery) {
        return deliveryRepository.save(delivery);
    }

    @Override
    @Transactional
    public Delivery updateDelivery(Long id, Delivery delivery) {
        return deliveryRepository.findById(id)
                .map(existing -> {
                    existing.setStatus(delivery.getStatus());
                    existing.setEstimatedDeliveryTime(delivery.getEstimatedDeliveryTime());
                    existing.setDeliveryNotes(delivery.getDeliveryNotes());
                    return deliveryRepository.save(existing);
                })
                .orElseThrow(() -> new DeliveryNotFoundException(id));
    }

    @Override
    public Delivery getDeliveryById(Long id) {
        return deliveryRepository.findById(id)
                .orElseThrow(() -> new DeliveryNotFoundException(id));
    }

    @Override
    public Delivery getDeliveryByParcelId(Long parcelId) {
        return deliveryRepository.findByParcelId(parcelId)
                .orElseThrow(() -> new DeliveryNotFoundException(parcelId));
    }

    @Override
    public List<Delivery> getAllDeliveries() {
        return deliveryRepository.findAll();
    }

    @Override
    public List<Delivery> getDeliveriesByStatus(Status status) {
        return deliveryRepository.findByStatus(status);
    }

    @Override
    public List<Delivery> getDeliveriesByDriver(Long driverId) throws Throwable {
        if (!userRepository.existsById(driverId)) {
            throw new Throwable(String.valueOf(driverId));
        }
        return deliveryRepository.findByDriverId(driverId);
    }

    @Override
    @Transactional
    public Delivery updateDeliveryStatus(Long id, Status status) {
        Delivery delivery = getDeliveryById(id);
        delivery.setStatus(status);
        return deliveryRepository.save(delivery);
    }

    @Override
    @Transactional
    public Delivery recordDeliveryProof(Long deliveryId, String signature, String photoUrl, String notes) {
        Delivery delivery = getDeliveryById(deliveryId);
        delivery.setRecipientSignature(signature);
        delivery.setDeliveryPhotoUrl(photoUrl);
        delivery.setNotes(notes);
        return deliveryRepository.save(delivery);
    }

    @Override
    @Transactional
    public Delivery assignDriverToDelivery(Long deliveryId, Long driverId) {
        Delivery delivery = getDeliveryById(deliveryId);
        User driver = userRepository.findById(driverId)
                .orElseThrow(() -> new UserNotFoundException(driverId));

        if (driver.getRole() != User.Role.DRIVER) {
            throw new IllegalArgumentException("User is not a driver");
        }

        delivery.setDriver(driver);
        return deliveryRepository.save(delivery);
    }

    @Override
    public List<Delivery> getPendingDeliveries() {
        return deliveryRepository.findByStatus(Status.ASSIGNED);
    }

    /**
     * @param driverId
     * @param o
     * @return
     */
    @Override
    public List getDriverDeliveries(Long driverId, Object o) {
        return List.of();
    }

    /**
     * @param deliveryId
     * @return
     */
    @Override
    public Object getDeliveryDetails(Long deliveryId) {
        return null;
    }

    /**
     * @param deliveryId
     * @param locationDTO
     * @return
     */
    @Override
    public Object addLocationUpdate(Long deliveryId, Object locationDTO) {
        return null;
    }
}