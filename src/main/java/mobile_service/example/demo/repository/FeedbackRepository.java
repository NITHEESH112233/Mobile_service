package mobile_service.example.demo.repository;

import mobile_service.example.demo.model.Feedback;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface FeedbackRepository extends JpaRepository<Feedback, Long> {
    Feedback findByServiceRequestId(Long serviceRequestId);
}
