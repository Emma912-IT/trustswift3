package school.trustswift3.DTO;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

public class CreditCardDTO {
    @NotBlank
    private String number;
    @NotBlank
    private String holderName;
    @NotBlank @Pattern(regexp = "\\d{2}/\\d{2}")
    private String expiry;
    @NotBlank @Size(min = 3, max = 4)
    private String cvv;

    // getters/setters
}