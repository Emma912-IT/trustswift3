package school.trustswift3.ServiceImpl;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import school.trustswift3.Entity.Transaction;
import school.trustswift3.Entity.Transaction.PaymentMethod;
import school.trustswift3.Entity.Transaction.Status;
import school.trustswift3.exception.TransactionNotFoundException;
import school.trustswift3.repository.TransactionRepository;
import school.trustswift3.service.TransactionService;
import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class TransactionServiceImpl implements TransactionService {

    private final TransactionRepository transactionRepository;

    @Override
    @Transactional
    public Transaction createTransaction(Transaction transaction) {
        transaction.setStatus(Status.PENDING);
        transaction.setCreatedAt(LocalDateTime.now());
        return transactionRepository.save(transaction);
    }

    @Override
    public Transaction getTransactionById(Long id) {
        return transactionRepository.findById(id)
                .orElseThrow(() -> new TransactionNotFoundException(id));
    }

    @Override
    public Transaction getTransactionByParcelId(Long parcelId) {
        return transactionRepository.findByParcelId(parcelId)
                .orElseThrow(() -> new TransactionNotFoundException(parcelId));
    }

    @Override
    public List<Transaction> getAllTransactions() {
        return transactionRepository.findAll();
    }

    @Override
    public List<Transaction> getTransactionsByStatus(Status status) {
        return transactionRepository.findByStatus(status);
    }

    @Override
    @Transactional
    public Transaction updateTransactionStatus(Long id, Status status) {
        Transaction transaction = getTransactionById(id);
        transaction.setStatus(status);
        if (status == Status.COMPLETED) {
            transaction.setProcessedAt(LocalDateTime.now());
        }
        return transactionRepository.save(transaction);
    }

    @Override
    @Transactional
    public Transaction processPayment(Long transactionId, PaymentMethod paymentMethod) {
        Transaction transaction = getTransactionById(transactionId);
        transaction.setPaymentMethod(paymentMethod);
        transaction.setStatus(Status.COMPLETED);
        transaction.setProcessedAt(LocalDateTime.now());
        return transactionRepository.save(transaction);
    }

    @Override
    @Transactional
    public Transaction refundTransaction(Long transactionId) {
        Transaction transaction = getTransactionById(transactionId);
        transaction.setStatus(Status.REFUNDED);
        return transactionRepository.save(transaction);
    }

    @Override
    public List<Transaction> getTransactionsByPaymentMethod(PaymentMethod paymentMethod) {
        return transactionRepository.findByPaymentMethod(paymentMethod);
    }
}