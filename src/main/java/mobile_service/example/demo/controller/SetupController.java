package mobile_service.example.demo.controller;

import mobile_service.example.demo.model.Part;
import mobile_service.example.demo.model.PhoneModel;
import mobile_service.example.demo.repository.PartRepository;
import mobile_service.example.demo.repository.PhoneModelRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/setup")
public class SetupController {

    @Autowired
    private PhoneModelRepository phoneModelRepository;

    @Autowired
    private PartRepository partRepository;

    @PostMapping("/models")
    public PhoneModel addPhoneModel(@RequestBody PhoneModel phoneModel) {
        return phoneModelRepository.save(phoneModel);
    }

    @GetMapping("/models")
    public List<PhoneModel> getAllPhoneModels() {
        return phoneModelRepository.findAll();
    }

    @PostMapping("/parts")
    public ResponseEntity<Part> addPart(@RequestBody Part part) {
        if (part.getPhoneModel() != null && part.getPhoneModel().getId() != null) {
            PhoneModel model = phoneModelRepository.findById(part.getPhoneModel().getId()).orElse(null);
            if (model != null) {
                part.setPhoneModel(model);
                return ResponseEntity.ok(partRepository.save(part));
            }
        }
        return ResponseEntity.badRequest().build();
    }

    @GetMapping("/parts/model/{modelId}")
    public List<Part> getPartsByModel(@PathVariable Long modelId) {
        return partRepository.findByPhoneModelId(modelId);
    }

    @GetMapping("/parts")
    public List<Part> getAllParts() {
        return partRepository.findAll();
    }
}
