package school.trustswift3.DTO;

import java.time.LocalDate;

public class SearchCriteriaDTO {
    private String trackingNumber;
    private Long userId;
    private LocalDate fromDate;
    private LocalDate toDate;
    private String status;
    private int page;
    private int size;

    // getters/setters
}