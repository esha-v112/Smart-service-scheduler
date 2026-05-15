package com.example.demo.controller;

import com.example.demo.entity.*;
import com.example.demo.repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.*;

@RestController
@RequestMapping("/api")
@CrossOrigin("*")
public class AppController {

    @Autowired private ServiceRepository sRepo;
    @Autowired private BookingRepository bRepo;
    @Autowired private UserRepository uRepo; // You'll need to create this Repo interface

   // --- AUTHENTICATION ---
    @PostMapping("/auth/signup")
    public AppUser signup(@RequestBody AppUser user) {
        // 1. Normalization: Trim spaces and convert to lowercase
        if (user.getEmail() != null) {
            user.setEmail(user.getEmail().trim().toLowerCase());
        }

        // 2. Server-side validation
        if (user.getEmail() == null || !user.getEmail().contains("@")) {
            throw new RuntimeException("Invalid email format");
        }
        
        // 3. Check if user already exists
        if (uRepo.findByEmail(user.getEmail()) != null) {
            throw new RuntimeException("Email already registered!");
        }
        
        // 4. Persistence: Save the normalized user to MySQL
        return uRepo.save(user);
    }

    @PostMapping("/auth/login")
    public Map<String, String> login(@RequestBody Map<String, String> creds) {
        // 1. Normalize the input from the login form
        String inputEmail = creds.get("email").trim().toLowerCase();
        String inputPass = creds.get("password");

        // 2. Lookup user in database
        AppUser user = uRepo.findByEmail(inputEmail);

        // 3. Validate credentials
        if (user != null && user.getPassword().equals(inputPass)) {
            Map<String, String> resp = new HashMap<>();
            resp.put("email", user.getEmail());
            resp.put("role", user.getRole());
            return resp;
        }
        
        throw new RuntimeException("Invalid Credentials");
    }
    // --- REMAINING SERVICE & BOOKING LOGIC---
    @GetMapping("/services")
    public List<ServiceEntity> getAll() { return sRepo.findAll(); }

    @PostMapping("/admin/services")
    public ServiceEntity addS(@RequestBody ServiceEntity s) { return sRepo.save(s); }

    @PutMapping("/admin/services/{id}")
    public ServiceEntity updateS(@PathVariable Long id, @RequestBody ServiceEntity upd) {
        return sRepo.findById(id).map(s -> {
            s.setName(upd.getName());
            s.setDescription(upd.getDescription());
            s.setPrice(upd.getPrice());
            return sRepo.save(s);
        }).orElseThrow();
    }

    @DeleteMapping("/admin/services/{id}")
    public void delS(@PathVariable Long id) { sRepo.deleteById(id); }

    @PostMapping("/user/book")
    public Booking book(@RequestBody Map<String, Object> payload) {
        return saveOrUpdateBooking(new Booking(), payload);
    }

    @PutMapping("/user/bookings/{id}")
    public Booking updateBooking(@PathVariable Long id, @RequestBody Map<String, Object> payload) {
        Booking existing = bRepo.findById(id).orElseThrow();
        return saveOrUpdateBooking(existing, payload);
    }

    private Booking saveOrUpdateBooking(Booking b, Map<String, Object> payload) {
        b.setUserName((String) payload.get("userName"));
        b.setEmail((String) payload.get("email"));
        b.setPhone((String) payload.get("phone"));
        b.setAddress((String) payload.get("address"));
        b.setAppointmentTime((String) payload.get("appointmentTime"));
        Long sId = Long.parseLong(payload.get("serviceId").toString());
        b.setService(sRepo.findById(sId).orElseThrow());
        return bRepo.save(b);
    }

    @GetMapping("/user/my-bookings")
    public List<Booking> getMy(@RequestParam String email) { return bRepo.findByEmail(email); }

    @DeleteMapping("/user/bookings/{id}")
    public void cancel(@PathVariable Long id) {
        bRepo.findById(id).map(b -> {
            b.setStatus("CANCELLED");
            return bRepo.save(b);
        }).orElseThrow();
    }
}