/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.example.GroupProject;

import java.util.List;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;

/**
 *
 * @author Studio20-10
 */
public interface DoctorRepository extends JpaRepository<Doctor, Long> {
    
    @EntityGraph(attributePaths = {"user"})
    @Override
    List<Doctor> findAll();
    
    @EntityGraph(attributePaths = {"user"})
    Doctor findByUserId(Long userId);
}
