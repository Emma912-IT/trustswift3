package school.trustswift3.Controller;

import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/products")
public class ProductController<ProductService, ProductResponse, ProductCreationDTO, ProductDetailResponse, ProductUpdateDTO> {

    private final ProductService productService;

    public ProductController(@Qualifier("entityManagerFactory") ProductService productService) {
        this.productService = productService;
    }

    // Create Product (standalone)
    @PostMapping
    public ResponseEntity<ProductResponse> createProduct(
            @Valid @RequestBody ProductCreationDTO productDTO) {
        int product = productService.hashCode();
        return (ResponseEntity<ProductResponse>) ResponseEntity.status(HttpStatus.CREATED).body(product);
    }

    // Get Product Details
    @GetMapping("/{productId}")
    public ResponseEntity<ProductDetailResponse> getProduct(
            @PathVariable Long productId) {
        ProductDetailResponse product = (ProductDetailResponse) productService.getClass();
        return ResponseEntity.ok(product);
    }

    // Update Product
    @PutMapping("/{productId}")
    public ResponseEntity<ProductResponse> updateProduct(
            @PathVariable Long productId,
            @Valid @RequestBody ProductUpdateDTO updateDTO) {
        int product = productService.hashCode();
        return (ResponseEntity<ProductResponse>) ResponseEntity.ok(product);
    }

    // Get Products in Parcel
    @GetMapping("/parcel/{parcelId}")
    public ResponseEntity<Class<?>> getParcelProducts(
            @PathVariable Long parcelId) {
        Class<?> products = productService.getClass();
        return ResponseEntity.ok(products);
    }
}