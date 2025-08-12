package school.trustswift3.Controller;

import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import school.trustswift3.Entity.Parcel;
import school.trustswift3.Service.ParcelService;

import java.util.List;

@RestController
@RequestMapping("/api/parcels")
public class ParcelController<ParcelResponse, ParcelCreationDTO, ParcelDetailResponse, ParcelUpdateDTO, LocationHistoryResponse, ProductResponse, ProductDTO> {

    private final ParcelService parcelService;

    public ParcelController(ParcelService parcelService) {
        this.parcelService = parcelService;
    }

    // Create Parcel (with Products)
    @PostMapping
    public ResponseEntity<ParcelResponse> createParcel(
            @Valid @RequestBody ParcelCreationDTO parcelDTO) {
        ParcelResponse parcel = (ParcelResponse) parcelService.createParcel((Parcel) parcelDTO);
        return ResponseEntity.status(HttpStatus.CREATED).body(parcel);
    }

    // Get Parcel Details
    @GetMapping("/{parcelId}")
    public ResponseEntity<ParcelDetailResponse> getParcel(
            @PathVariable Long parcelId) {
        ParcelDetailResponse parcel = parcelService.getParcelDetails(parcelId);
        return ResponseEntity.ok(parcel);
    }

    // Update Parcel
    @PutMapping("/{parcelId}")
    public ResponseEntity<ParcelResponse> updateParcel(
            @PathVariable Long parcelId,
            @Valid @RequestBody ParcelUpdateDTO updateDTO) {
        ParcelResponse parcel = (ParcelResponse) parcelService.updateParcel(parcelId, (Parcel) updateDTO);
        return ResponseEntity.ok(parcel);
    }

    // Get Parcel's Location History
    @GetMapping("/{parcelId}/tracking")
    public ResponseEntity<List<LocationHistoryResponse>> getParcelTracking(
            @PathVariable Long parcelId) {
        List<LocationHistoryResponse> history = parcelService.getLocationHistory(parcelId);
        return ResponseEntity.ok(history);
    }

    // Add Product to Parcel
    @PostMapping("/{parcelId}/products")
    public ResponseEntity<ProductResponse> addProductToParcel(
            @PathVariable Long parcelId,
            @Valid @RequestBody ProductDTO productDTO) {
        ProductResponse product = parcelService.addProductToParcel(parcelId, productDTO);
        return ResponseEntity.status(HttpStatus.CREATED).body(product);
    }
}