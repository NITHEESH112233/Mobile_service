package mobile_service.example.demo.repository;

import mobile_service.example.demo.model.Payment;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PaymentRepository extends JpaRepository<Payment, Long> {
    Payment findByServiceRequestId(Long serviceRequestId);
}
