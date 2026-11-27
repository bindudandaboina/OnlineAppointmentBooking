
package com.Appointment.OnlineAppointmentBooking.Repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.Appointment.OnlineAppointmentBooking.Model.Patient;

public interface PatientRepo extends JpaRepository<Patient, Long> {

    // Check whether email already exists
    boolean existsByEmail(String email);

    // Find patient by email
    Optional<Patient> findByEmail(String email);

    // Find patient by patient name
    List<Patient> findByPatientName(String patientName);

    // Find patient by phone number
    Optional<Patient> findByPhoneNumber(String phoneNumber);

    // Find patients by age
    List<Patient> findByAge(Integer age);

    // Find patients by gender
    List<Patient> findByGender(String gender);

    // Find patients by patient name (partial search)
    List<Patient> findByPatientNameContaining(String patientName);

    // Find patients by name ignoring case
    List<Patient> findByPatientNameIgnoreCase(String patientName);

    // Find patient by email and password
    Optional<Patient> findByEmailAndPassword(String email, String password);

    // Find patients older than a given age
    List<Patient> findByAgeGreaterThan(Integer age);

    // Find patients younger than a given age
    List<Patient> findByAgeLessThan(Integer age);

    // Find patients by gender and age
    List<Patient> findByGenderAndAge(String gender, Integer age);

    // Count patients by gender
    long countByGender(String gender);

    // Delete patient by email
    void deleteByEmail(String email);
}
