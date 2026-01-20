// This line defines the "package" where this file belongs.
// A package is like a folder that groups related files together.
// Here, the package is called "com.springboot.json_using_jackson.controller".
package com.springboot.json_using_jackson.controller;

import com.springboot.json_using_jackson.model.User; // Importing the User model (with Jackson annotations).
import org.springframework.http.HttpStatus;          // Provides HTTP status codes (e.g., 200 OK, 201 CREATED).
import org.springframework.http.ResponseEntity;     // Represents an HTTP response with status + body.
import org.springframework.web.bind.annotation.*;   // Provides REST API annotations (e.g., @RestController, @GetMapping).

import java.time.LocalDate;                         // Used to set date of birth (dob).
import java.util.List;                              // Used to store multiple users.
import java.util.concurrent.CopyOnWriteArrayList;   // Thread-safe list implementation.
import java.util.concurrent.atomic.AtomicInteger;   // Used to auto-increment user IDs safely.

// @RestController → Marks this class as a REST controller.
// It tells Spring Boot: "This class will handle HTTP requests and return JSON responses."
@RestController

// @RequestMapping("/api/users") → Base URL for all endpoints in this controller.
// Example: http://localhost:8080/api/users
@RequestMapping("/api/users")
public class UserController {

    // Thread-safe list to store users in memory.
    // CopyOnWriteArrayList → Safe for concurrent access (multiple requests at the same time).
    private final List<User> users = new CopyOnWriteArrayList<>();

    // AtomicInteger → Used to generate unique IDs for new users.
    // Starts at 2 because we already add one user in the constructor.
    private final AtomicInteger idCounter = new AtomicInteger(2);

    // Constructor → Adds one default user when the application starts.
    // This ensures that GET requests always return at least one user.
    public UserController() {
        users.add(new User(
                1, "Vishnu Chauhan", "secret123",
                LocalDate.of(1998, 5, 20), "vishnu@example.com"
        ));
    }

    // ================================
    // Endpoint 1: GET /api/users
    // ================================
    // Returns all users in the list.
    // Example: GET http://localhost:8080/api/users
    //
    // Jackson automatically converts the List<User> into JSON.
    // Thanks to annotations in User:
    // - password is ignored (@JsonIgnore)
    // - name is renamed to "full_name" (@JsonProperty)
    // - dob is formatted as yyyy-MM-dd (@JsonFormat)
    // - email is omitted if null (@JsonInclude.NON_NULL)
    @GetMapping
    public List<User> getAllUsers() {
        return users;
    }

    // ================================
    // Endpoint 2: GET /api/users/{id}
    // ================================
    // Returns a single user by ID.
    // Example: GET http://localhost:8080/api/users/1
    //
    // @PathVariable → Extracts "id" from the URL.
    // Stream API → Searches for user with matching ID.
    // ResponseEntity.ok(user) → Returns 200 OK with user data.
    // ResponseEntity.notFound().build() → Returns 404 Not Found if user doesn’t exist.
    @GetMapping("/{id}")
    public ResponseEntity<User> getUser(@PathVariable int id) {
        return users.stream()
                .filter(u -> u.getId() == id)       // Find user with matching ID
                .findFirst()
                .map(ResponseEntity::ok)            // If found → return 200 OK
                .orElse(ResponseEntity.notFound().build()); // If not found → return 404
    }

    // ================================
    // Endpoint 3: POST /api/users
    // ================================
    // Creates a new user and adds it to the list.
    // Example: POST http://localhost:8080/api/users
    //
    // Request Body (JSON):
    // {
    //   "full_name": "Harman",
    //   "password": "mypassword",
    //   "dob": "1995-01-20",
    //   "email": "harman@example.com"
    // }
    //
    // Response:
    // - ID is auto-generated using idCounter.
    // - Returns 201 CREATED with the new user object.
    @PostMapping
    public ResponseEntity<User> createUser(@RequestBody User user) {
        user.setId(idCounter.getAndIncrement()); // Auto-generate ID
        users.add(user);                         // Add user to list
        return ResponseEntity.status(HttpStatus.CREATED).body(user); // Return 201 Created
    }
}