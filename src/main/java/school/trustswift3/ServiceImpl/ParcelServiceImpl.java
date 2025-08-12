package school.trustswift3.ServiceImpl;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import school.trustswift3.Entity.Parcel;
import school.trustswift3.Entity.Parcel.Status;
import school.trustswift3.Service.ParcelService;
import java.util.List;
import java.util.Optional;

@SuppressWarnings("ALL")
@Service
@RequiredArgsConstructor
public class ParcelServiceImpl implements ParcelService {

    private final ParcelServiceImpl parcelServiceImpl;

    @Override
    @Transactional
    public Parcel createParcel(Parcel parcel) {
        return parcelServiceImpl.save(parcel);
    }

    private Parcel save(Parcel parcel) {
            return null;
    }

    @Override
    @Transactional
    public Parcel updateParcel(Long id, Parcel parcel) {
        Parcel existing = (Parcel) parcelServiceImpl.findById(id)
                .orElseThrow();

        existing.setDescription(parcel.getDescription());
        existing.setWeight(parcel.getWeight());
        existing.setDimensions(parcel.getDimensions());
        existing.setStatus(parcel.getStatus());

        return parcelServiceImpl.save(existing);
    }

    private Optional<Object> findById(Long id) {
        return Optional.empty();
    }

    @Override
    public Parcel getParcelById(Long id) {
        return (Parcel) parcelServiceImpl.findById(id)
                .orElseThrow();
    }

    /**
     * @param trackingNumber
     * @return
     */
    @Override
    public Parcel getParcelByTrackingNumber(String trackingNumber) {
        return null;
    }

    @Override
    public List<Parcel> getAllParcels() {
        return parcelServiceImpl.findAll();
    }

    private List<Parcel> findAll() {
        return null;
    }

    @Override
    public List<Parcel> getParcelsByStatus(Status status) {
        return parcelServiceImpl.findByStatus(status);
    }

    private List<Parcel> findByStatus(Status status) {
        return null;
    }

    @Override
    @Transactional
    public void deleteParcel(Long id) throws Throwable {
        if (!parcelServiceImpl.existsById(id)) {
            throw new Throwable(String.valueOf(id));
        }
        parcelServiceImpl.deleteById(id);
    }

    private void deleteById(Long id) {

    }

    private boolean existsById(Long id) {
        return false;
    }

    /**
     */
    @Override
    public Parcel updateParcelStatus(Long id, ch.qos.logback.core.status.Status status) {
        return null;
    }

    @Transactional
    @Override
    public Parcel updateParcelStatus(Long id, Status status) {
        Parcel parcel = getParcelById(id);
        parcel.setStatus(status);
        return parcelServiceImpl.save(parcel);
    }

    @Override
    public List<Parcel> getParcelsBySender(Long senderId) {
        return parcelServiceImpl.findBySenderId(senderId);
    }

    private List<Parcel> findBySenderId(Long senderId) {
        return null;
    }

    @Override
    public List<Parcel> getParcelsByReceiver(Long receiverId) {
        return parcelServiceImpl.findByReceiverId(receiverId);
    }

    /**
     * @param parcelId
     * @param deliveryId
     * @return
     */
    @Override
    public Parcel assignDeliveryToParcel(Long parcelId, Long deliveryId) {
        return null;
    }

    private List<Parcel> findByReceiverId(Long receiverId) {
        return null;
    }

    private static final class ParcelNotFoundException {
        public ParcelNotFoundException(Long id) {
        }
    }
}