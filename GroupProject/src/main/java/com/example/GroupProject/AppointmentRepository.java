/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.example.GroupProject;

/**
 *
 * @author Studio20-10
 */
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import java.util.List;

public interface AppointmentRepository extends JpaRepository<Appointment, Long> {
    
    // Find appointments by patient
    @Query("SELECT a FROM Appointment a LEFT JOIN FETCH a.doctor d LEFT JOIN FETCH d.user WHERE a.patient.id = :patientId ORDER BY a.appointmentDateTime DESC")
    List<Appointment> findByPatientId(@Param("patientId") Long patientId);
    
    // Find appointments by doctor
    @Query("SELECT a FROM Appointment a LEFT JOIN FETCH a.patient WHERE a.doctor.id = :doctorId ORDER BY a.appointmentDateTime DESC")
    List<Appointment> findByDoctorId(@Param("doctorId") Long doctorId);
    
    // Find upcoming appointments
    @Query("SELECT a FROM Appointment a WHERE a.doctor.id = :doctorId AND a.appointmentDateTime > CURRENT_TIMESTAMP AND a.status = 'SCHEDULED' ORDER BY a.appointmentDateTime")
    List<Appointment> findUpcomingByDoctorId(@Param("doctorId") Long doctorId);
}
