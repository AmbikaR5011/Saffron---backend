package com.example.saffron.Controller;

import com.example.saffron.Model.User;
import com.example.saffron.Repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/users")
@CrossOrigin(origins = "http://localhost:5173", allowedHeaders = "*", methods = {RequestMethod.POST, RequestMethod.GET, RequestMethod.OPTIONS})
public class UserController {

    @Autowired
    private UserRepository userRepository;

    // Get all users (useful for testing)
    @GetMapping
    public List<User> getAllUsers() {
        return userRepository.findAll();
    }

    // Get specific user profile
    @GetMapping("/{id}")
    public User getUserById(@PathVariable Long id) {
        return userRepository.findById(id).orElse(null);
    }

    // Create a new user (Signup logic)
    @PostMapping("/register")
    public ResponseEntity<?> registerUser(@RequestBody User user) {
        // Check if username already exists
        if (userRepository.findByUsername(user.getUsername()) != null) {
            return ResponseEntity.badRequest().body("Username is already taken, your highness.");
        }
        return ResponseEntity.ok(userRepository.save(user));
    }

    @PostMapping("/login")
    public ResponseEntity<?> loginUser(@RequestBody User loginDetails) {
        // 1. Fetch user from DB
        User user = userRepository.findByUsername(loginDetails.getUsername());

        // 2. Validate user existence
        if (user == null) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Username not found.");
        }

        // 3. Validate password (case-sensitive)
        if (user.getPassword().equals(loginDetails.getPassword())) {
            return ResponseEntity.ok(user);
        } else {
            // This specific status (401) triggers the React error message
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Invalid password.");
        }
    }
}
