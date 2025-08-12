package school.trustswift3.Service;

import jakarta.validation.Valid;
import school.trustswift3.Entity.Transaction;
import school.trustswift3.Entity.Transaction.PaymentMethod;
import school.trustswift3.Entity.Transaction.Status;
import java.util.List;

public interface TransactionService {
    Transaction createTransaction(Transaction transaction);
    Transaction getTransactionById(Long id);
    Transaction getTransactionByParcelId(Long parcelId);
    List<Transaction> getAllTransactions();
    List<Transaction> getTransactionsByStatus(Status status);
    Transaction updateTransactionStatus(Long id, Status status);
    Transaction processPayment(Long transactionId, PaymentMethod paymentMethod);
    Transaction refundTransaction(Long transactionId);
    List<Transaction> getTransactionsByPaymentMethod(PaymentMethod paymentMethod);

    <TransactionResponse, TransactionRequest> TransactionResponse processTransaction(TransactionRequest transactionRequest);

    <TransactionDetailResponse> TransactionDetailResponse getTransactionDetails(Long transactionId);

    <TransactionResponse> List<TransactionResponse> getUserTransactions(Long userId);

    <TransactionResponse> TransactionResponse getParcelTransaction(Long parcelId);

    <TransactionResponse> TransactionResponse processRefund(Long transactionId);
}