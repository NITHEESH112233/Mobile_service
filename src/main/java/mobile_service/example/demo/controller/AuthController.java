package mobile_service.example.demo.controller;

import mobile_service.example.demo.model.User;
import mobile_service.example.demo.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
@CrossOrigin(origins = "*")
public class AuthController {

    @Autowired
    private UserRepository userRepository;

    @PostMapping("/login")
    public ResponseEntity<User> login(@RequestBody User loginReq) {
        // Hardcoded admin — not stored in DB
        if ("admin".equals(loginReq.getUsername()) && "admin123".equals(loginReq.getPassword())) {
            User admin = new User();
            admin.setId(0L);
            admin.setUsername("admin");
            admin.setRole("ADMIN");
            return ResponseEntity.ok(admin);
        }

        // Normal user — looked up from DB
        User user = userRepository.findByUsername(loginReq.getUsername());
        if (user != null && user.getPassword().equals(loginReq.getPassword())) {
            return ResponseEntity.ok(user);
        }

        return ResponseEntity.status(401).build();
    }

    @PostMapping("/register")
    public ResponseEntity<User> register(@RequestBody User user) {
        if (user.getUsername() == null || user.getUsername().isBlank()) {
            return ResponseEntity.badRequest().build();
        }
        if (user.getPassword() == null || user.getPassword().isBlank()) {
            return ResponseEntity.badRequest().build();
        }

        // Prevent duplicate usernames
        User existing = userRepository.findByUsername(user.getUsername());
        if (existing != null) {
            return ResponseEntity.status(409).build(); // 409 Conflict
        }

        user.setRole("USER");
        User savedUser = userRepository.save(user);
        System.out.println("✅ New user registered: " + savedUser.getUsername() + " (ID=" + savedUser.getId() + ")");
        return ResponseEntity.ok(savedUser);
    }

    @GetMapping("/users")
    public java.util.List<User> getAllUsers() {
        return userRepository.findAll(); // For debug — can be removed later
    }
}
