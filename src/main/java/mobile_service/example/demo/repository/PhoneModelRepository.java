package mobile_service.example.demo.repository;

import mobile_service.example.demo.model.PhoneModel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PhoneModelRepository extends JpaRepository<PhoneModel, Long> {
}
