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
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

@Service
public class DoctorService {
    
    @Autowired
    private DoctorRepository doctorRepository;
    
    @Autowired
    private UserRepository userRepository;
    
    public List<Doctor> getAllDoctors() {
        return doctorRepository.findAll();
    }
    
    public Doctor getDoctorById(Long id) {
        return doctorRepository.findById(id).orElse(null);
    }
    
    public Doctor getDoctorByUserId(Long userId) {
        return doctorRepository.findByUserId(userId);
    }
    
    @Transactional
    public Doctor createDoctorProfile(Doctor doctor, Long userId) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));
        
        if (!user.getRole().equalsIgnoreCase("DOCTOR")) {
            throw new RuntimeException("User is not a doctor");
        }
        
        doctor.setUser(user);
        Doctor savedDoctor = doctorRepository.save(doctor);
        
        user.setDoctorProfile(savedDoctor);
        userRepository.save(user);
        
        return savedDoctor;
    }
}
