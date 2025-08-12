package school.trustswift3.Repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import school.trustswift3.Entity.Transaction;
import school.trustswift3.Entity.Transaction.PaymentMethod;
import school.trustswift3.Entity.Transaction.Status;
import java.util.List;
import java.util.Optional;

public interface TransactionRepository extends JpaRepository<Transaction, Long> {
    Optional<Transaction> findByParcelId(Long parcelId);
    List<Transaction> findByStatus(Status status);
    List<Transaction> findByPaymentMethod(PaymentMethod paymentMethod);

    @Query("SELECT t FROM Transaction t WHERE t.amount > :minAmount")
    List<Transaction> findTransactionsAboveAmount(@Param("minAmount") Double minAmount);
}