package mobile_service.example.demo.controller;

import mobile_service.example.demo.model.Feedback;
import mobile_service.example.demo.model.ServiceRequest;
import mobile_service.example.demo.repository.FeedbackRepository;
import mobile_service.example.demo.repository.ServiceRequestRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/api/feedback")
public class FeedbackController {

    @Autowired
    private FeedbackRepository feedbackRepository;

    @Autowired
    private ServiceRequestRepository requestRepository;

    @PostMapping
    public ResponseEntity<Feedback> submitFeedback(@RequestBody Feedback feedback) {
        if (feedback.getServiceRequest() != null && feedback.getServiceRequest().getId() != null) {
            ServiceRequest req = requestRepository.findById(feedback.getServiceRequest().getId()).orElse(null);
            if (req != null && "COMPLETED".equals(req.getStatus())) {
                feedback.setServiceRequest(req);
                feedback.setSubmittedAt(LocalDateTime.now());
                return ResponseEntity.ok(feedbackRepository.save(feedback));
            }
        }
        return ResponseEntity.badRequest().build();
    }

    @GetMapping
    public List<Feedback> getAllFeedback() {
        return feedbackRepository.findAll();
    }

    @GetMapping("/request/{requestId}")
    public ResponseEntity<Feedback> getFeedbackForRequest(@PathVariable Long requestId) {
        Feedback f = feedbackRepository.findByServiceRequestId(requestId);
        if (f != null) {
            return ResponseEntity.ok(f);
        }
        return ResponseEntity.notFound().build();
    }
}
