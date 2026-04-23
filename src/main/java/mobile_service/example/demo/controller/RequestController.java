package mobile_service.example.demo.controller;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import mobile_service.example.demo.model.Part;
import mobile_service.example.demo.model.ServiceRequest;
import mobile_service.example.demo.model.ServiceRequestPart;
import mobile_service.example.demo.model.User;
import mobile_service.example.demo.repository.PartRepository;
import mobile_service.example.demo.repository.ServiceRequestPartRepository;
import mobile_service.example.demo.repository.ServiceRequestRepository;
import mobile_service.example.demo.repository.UserRepository;

@RestController
@RequestMapping("/api/requests")
public class RequestController {

    @Autowired
    private ServiceRequestRepository requestRepository;

    @Autowired
    private ServiceRequestPartRepository requestPartRepository;

    @Autowired
    private PartRepository partRepository;

    @Autowired
    private UserRepository userRepository;

    @PostMapping
    public ServiceRequest registerRequest(@RequestBody ServiceRequest request) {
        if (request.getUser() != null && request.getUser().getId() != null) {
            User existingUser = userRepository.findById(request.getUser().getId()).orElse(null);
            request.setUser(existingUser);
        } else {
            request.setUser(null);
        }
        request.setStatus("PENDING");
        request.setCreatedAt(LocalDateTime.now());
        return requestRepository.save(request);
    }

    @GetMapping
    public List<ServiceRequest> getAllRequests() {
        return requestRepository.findAll();
    }

    @GetMapping("/user/{userId}")
    public List<ServiceRequest> getRequestsByUser(@PathVariable Long userId) {
        return requestRepository.findByUserId(userId);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ServiceRequest> getRequestById(@PathVariable Long id) {
        return requestRepository.findById(id).map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
    }

    @PostMapping("/{id}/parts")
    public ResponseEntity<ServiceRequestPart> addPartToRequest(@PathVariable Long id, @RequestBody ServiceRequestPart requestPart) {
        ServiceRequest req = requestRepository.findById(id).orElse(null);
        Part part = partRepository.findById(requestPart.getPart().getId()).orElse(null);
        if (req != null && part != null) {
            requestPart.setServiceRequest(req);
            requestPart.setPart(part);
            requestPart.setPriceAtTimeOfRepair(part.getPrice());
            return ResponseEntity.ok(requestPartRepository.save(requestPart));
        }
        return ResponseEntity.badRequest().build();
    }

    @GetMapping("/{id}/parts")
    public List<ServiceRequestPart> getPartsForRequest(@PathVariable Long id) {
        return requestPartRepository.findByServiceRequestId(id);
    }

    @PostMapping("/{id}/complete")
    public ResponseEntity<ServiceRequest> completeRequest(@PathVariable Long id) {
        ServiceRequest req = requestRepository.findById(id).orElse(null);
        if (req != null) {
            req.setStatus("COMPLETED");
            req.setCompletedAt(LocalDateTime.now());
            
            // Calculate total cost
            List<ServiceRequestPart> parts = requestPartRepository.findByServiceRequestId(id);
            BigDecimal total = BigDecimal.ZERO;
            for (ServiceRequestPart srp : parts) {
                total = total.add(srp.getPriceAtTimeOfRepair().multiply(new BigDecimal(srp.getQuantity())));
            }
            req.setTotalCost(total);
            
            return ResponseEntity.ok(requestRepository.save(req));
        }
        return ResponseEntity.notFound().build();
    }
}
