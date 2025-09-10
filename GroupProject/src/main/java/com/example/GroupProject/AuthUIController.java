/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.example.GroupProject;

import java.util.List;
import java.util.Optional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

/**
 *
 * @author Studio20-10
 */
@Controller
public class AuthUIController {

    @Autowired
    private UserService userService;
    
    @Autowired
    private UserRepository userRepo;

    @Autowired
    private DoctorService doctorService;

    @Autowired
    private AppointmentService appointmentService; // Add this

    @GetMapping("/")
    public String home(Model model, Authentication authentication) {
        List<Doctor> doctors = doctorService.getAllDoctors();
        model.addAttribute("doctors", doctors);
        
        // Check if user is a doctor
        if (authentication != null && authentication.isAuthenticated()) {
            boolean isDoctor = authentication.getAuthorities().stream()
                    .anyMatch(auth -> auth.getAuthority().equals("ROLE_DOCTOR"));
            model.addAttribute("isDoctor", isDoctor);
        } else {
            model.addAttribute("isDoctor", false);
        }
        
        return "home";
    }

    @GetMapping("/login")
    public String loginPage() {
        return "login";
    }

    @GetMapping("/signup")
    public String signupPage(Model model) {
        model.addAttribute("user", new User());
        return "signup";
    }

    @PostMapping("/signup")
    public String signupSubmit(@ModelAttribute User user, Model model) {
        try {
            userService.register(user.getUsername(), user.getEmail(), user.getPassword());
            return "redirect:/login?signupSuccess";
        } catch (Exception e) {
            model.addAttribute("errorMessage", e.getMessage());
            return "signup";
        }
    }

    @GetMapping("/forgot-password")
    public String forgotPasswordPage() {
        return "forgot-password";
    }

    @PostMapping("/forgot-password")
    public String forgotPasswordSubmit(@RequestParam("email") String email, Model model) {
        try {
            userService.processForgotPassword(email);
            return "redirect:/forgot-password?success";
        } catch (Exception e) {
            return "redirect:/forgot-password?error=" + e.getMessage();
        }
    }

    @GetMapping("/reset-password")
    public String resetPasswordPage(@RequestParam("token") String token, Model model) {
        model.addAttribute("token", token);
        return "reset-password";
    }

    @PostMapping("/reset-password")
    public String resetPasswordSubmit(@RequestParam("token") String token,
            @RequestParam("password") String password,
            @RequestParam("confirmPassword") String confirmPassword,
            Model model) {
        if (!password.equals(confirmPassword)) {
            return "redirect:/reset-password?token=" + token + "&error=Passwords do not match";
        }
        try {
            userService.processResetPassword(token, password);
            return "redirect:/login?resetSuccess";
        } catch (Exception e) {
            return "redirect:/reset-password?token=" + token + "&error=" + e.getMessage();
        }
    }

    @GetMapping("/website")
    public String website() {
        return "website";
    }

    @GetMapping("/doctorsite")
    public String doctorsite() {
        return "doctorsite";
    }

    // ADD DASHBOARD METHODS HERE:
    
    @GetMapping("/dashboard")
    public String showDashboard(Authentication authentication, Model model) {
        // Add user information to the model
        if (authentication != null && authentication.isAuthenticated()) {
            String username = authentication.getName();
            model.addAttribute("username", username);
            
            // Check user role
            boolean isDoctor = authentication.getAuthorities().stream()
                    .anyMatch(auth -> auth.getAuthority().equals("ROLE_DOCTOR"));
            boolean isPatient = authentication.getAuthorities().stream()
                    .anyMatch(auth -> auth.getAuthority().equals("ROLE_PATIENT"));
            boolean isAdmin = authentication.getAuthorities().stream()
                    .anyMatch(auth -> auth.getAuthority().equals("ROLE_ADMIN"));
            
            model.addAttribute("isDoctor", isDoctor);
            model.addAttribute("isPatient", isPatient);
            model.addAttribute("isAdmin", isAdmin);
        }
        return "dashboard";
    }

    @GetMapping("/profile")
    public String showProfile(Authentication authentication, Model model) {
        if (authentication != null && authentication.isAuthenticated()) {
            String username = authentication.getName();
            Optional<User> user = userRepo.findByUsername(username);
            model.addAttribute("user", user.get());
        }
        return "profile";
    }

    // Optional: Add method to handle doctor dashboard with data
    @GetMapping("/doctor-dashboard")
    public String showDoctorDashboard(Authentication authentication, Model model) {
        if (authentication != null && authentication.isAuthenticated()) {
            String username = authentication.getName();
            Optional<User> doctorUser = userRepo.findByUsername(username);
            Doctor doctor = doctorService.getDoctorByUserId(doctorUser.get().getId());
            
            if (doctor != null) {
                // Get doctor's appointments
                List<Appointment> appointments = appointmentService.getDoctorAppointments(doctor.getId());
                model.addAttribute("appointments", appointments);
                model.addAttribute("doctor", doctor);
            }
            
            model.addAttribute("username", username);
        }
        return "doctor-dashboard";
    }

    // Optional: Add method to handle patient dashboard with data
    @GetMapping("/patient-dashboard")
    public String showPatientDashboard(Authentication authentication, Model model) {
        if (authentication != null && authentication.isAuthenticated()) {
            String username = authentication.getName();
            Optional<User> patient = userRepo.findByUsername(username);
            
            if (patient.isPresent()) {
                // Get patient's appointments
                List<Appointment> appointments = appointmentService.getPatientAppointments(patient.get().getId());
                model.addAttribute("appointments", appointments);
            }
            
            model.addAttribute("username", username);
        }
        return "patient-dashboard";
    }
}