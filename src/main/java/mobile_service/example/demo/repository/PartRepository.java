package mobile_service.example.demo.repository;

import mobile_service.example.demo.model.Part;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface PartRepository extends JpaRepository<Part, Long> {
    List<Part> findByPhoneModelId(Long phoneModelId);
}
