/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.example.GroupProject;

/**
 *
 * @author Studio20-10
 */

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Controller
@RequestMapping("/appointments")
public class AppointmentController {

    @Autowired
    private AppointmentService appointmentService;

    @Autowired
    private DoctorService doctorService;

    @Autowired
    private UserRepository userService;

    // Book appointment form
    @GetMapping("/booking/{doctorId}")
    public String showBookingForm(@PathVariable Long doctorId, Model model, Authentication authentication) {
        Doctor doctor = doctorService.getDoctorById(doctorId);
        if (doctor == null) {
            return "redirect:/";
        }

        model.addAttribute("doctor", doctor);
        model.addAttribute("appointment", new Appointment());
        return "appointment-booking";
    }

    // Process appointment booking
    @PostMapping("/book")
    public String bookAppointment(@RequestParam Long doctorId,
                                 @RequestParam String appointmentDateTime,
                                 @RequestParam String reason,
                                 Authentication authentication) {
        String username = authentication.getName();
        Optional<User> opPatient = userService.findByUsername(username);
        User patient = opPatient.get();

        LocalDateTime dateTime = LocalDateTime.parse(appointmentDateTime);
        appointmentService.bookAppointment(patient.getId(), doctorId, dateTime, reason);

        return "redirect:/appointments/my-appointments";
    }

    // View patient's appointments
    @GetMapping("/my-appointments")
    public String viewMyAppointments(Model model, Authentication authentication) {
        String username = authentication.getName();
        Optional<User> opPatient = userService.findByUsername(username);
        User patient = opPatient.get();
        
        List<Appointment> appointments = appointmentService.getPatientAppointments(patient.getId());
        model.addAttribute("appointments", appointments);
        
        return "patient-appointments";
    }

    // View doctor's appointments
    @GetMapping("/doctor-appointments")
    public String viewDoctorAppointments(Model model, Authentication authentication) {
        String username = authentication.getName();
        Optional<User> opDoctor = userService.findByUsername(username);
        User doctorUser = opDoctor.get();
        Doctor doctor = doctorService.getDoctorByUserId(doctorUser.getId());
        
        if (doctor != null) {
            List<Appointment> appointments = appointmentService.getDoctorAppointments(doctor.getId());
            model.addAttribute("appointments", appointments);
        }
        
        return "doctor-appointments";
    }

    // Cancel appointment
    @PostMapping("/cancel/{appointmentId}")
    public String cancelAppointment(@PathVariable Long appointmentId) {
        appointmentService.cancelAppointment(appointmentId);
        return "redirect:/appointments/my-appointments";
    }

    // Update appointment status (for doctors)
    @PostMapping("/update-status/{appointmentId}")
    public String updateAppointmentStatus(@PathVariable Long appointmentId, 
                                         @RequestParam String status) {
        appointmentService.updateAppointmentStatus(appointmentId, status);
        return "redirect:/appointments/doctor-appointments";
    }
}