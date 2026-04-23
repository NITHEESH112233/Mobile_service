package mobile_service.example.demo.controller;

import mobile_service.example.demo.model.Payment;
import mobile_service.example.demo.model.ServiceRequest;
import mobile_service.example.demo.repository.PaymentRepository;
import mobile_service.example.demo.repository.ServiceRequestRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/api/payments")
public class PaymentController {

    @Autowired
    private PaymentRepository paymentRepository;

    @Autowired
    private ServiceRequestRepository requestRepository;

    @PostMapping
    public ResponseEntity<Payment> processPayment(@RequestBody Payment payment) {
        if (payment.getServiceRequest() != null && payment.getServiceRequest().getId() != null) {
            ServiceRequest req = requestRepository.findById(payment.getServiceRequest().getId()).orElse(null);
            if (req != null && "COMPLETED".equals(req.getStatus())) {
                Payment existing = paymentRepository.findByServiceRequestId(req.getId());
                if (existing != null) {
                    return ResponseEntity.badRequest().build(); // Already paid
                }
                payment.setServiceRequest(req);
                payment.setStatus("SUCCESS");
                payment.setPaymentDate(LocalDateTime.now());
                return ResponseEntity.ok(paymentRepository.save(payment));
            }
        }
        return ResponseEntity.badRequest().build();
    }

    @GetMapping
    public List<Payment> getAllPayments() {
        return paymentRepository.findAll();
    }

    @GetMapping("/request/{requestId}")
    public ResponseEntity<Payment> getPaymentForRequest(@PathVariable Long requestId) {
        Payment p = paymentRepository.findByServiceRequestId(requestId);
        if (p != null) {
            return ResponseEntity.ok(p);
        }
        return ResponseEntity.notFound().build();
    }
}
