package school.trustswift3.Controller;

import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import school.trustswift3.Service.TransactionService;

import java.util.List;

@RestController
@RequestMapping("/api/transactions")
public class TransactionController<TransactionResponse, TransactionRequest, TransactionDetailResponse> {

    private final TransactionService transactionService;

    public TransactionController(TransactionService transactionService) {
        this.transactionService = transactionService;
    }

    // Process Payment
    @PostMapping
    public ResponseEntity<TransactionResponse> processTransaction(
            @Valid @RequestBody TransactionRequest transactionRequest) {
        TransactionResponse transaction = transactionService.processTransaction(transactionRequest);
        return ResponseEntity.status(HttpStatus.CREATED).body(transaction);
    }

    // Get Transaction by ID
    @GetMapping("/{transactionId}")
    public ResponseEntity<TransactionDetailResponse> getTransaction(
            @PathVariable Long transactionId) {
        TransactionDetailResponse transaction = transactionService.getTransactionDetails(transactionId);
        return ResponseEntity.ok(transaction);
    }

    // Get User's Transactions
    @GetMapping("/user/{userId}")
    public ResponseEntity<List<TransactionResponse>> getUserTransactions(
            @PathVariable Long userId) {
        List<TransactionResponse> transactions = transactionService.getUserTransactions(userId);
        return ResponseEntity.ok(transactions);
    }

    // Get Parcel's Transaction
    @GetMapping("/parcel/{parcelId}")
    public ResponseEntity<TransactionResponse> getParcelTransaction(
            @PathVariable Long parcelId) {
        TransactionResponse transaction = transactionService.getParcelTransaction(parcelId);
        return ResponseEntity.ok(transaction);
    }

    // Refund Transaction
    @PostMapping("/{transactionId}/refund")
    public ResponseEntity<TransactionResponse> refundTransaction(
            @PathVariable Long transactionId) {
        TransactionResponse transaction = transactionService.processRefund(transactionId);
        return ResponseEntity.ok(transaction);
    }
}