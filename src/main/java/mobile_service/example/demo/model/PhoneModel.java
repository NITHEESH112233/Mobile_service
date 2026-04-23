package mobile_service.example.demo.model;

import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
public class PhoneModel {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String brand;

    @Column(nullable = false, unique = true)
    private String modelName;
}
