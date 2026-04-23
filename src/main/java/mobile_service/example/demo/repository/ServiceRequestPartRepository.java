package mobile_service.example.demo.repository;

import mobile_service.example.demo.model.ServiceRequestPart;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ServiceRequestPartRepository extends JpaRepository<ServiceRequestPart, Long> {
    List<ServiceRequestPart> findByServiceRequestId(Long serviceRequestId);
}
