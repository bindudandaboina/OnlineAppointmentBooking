package com.Appointment.OnlineAppointmentBooking.Repository;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.Appointment.OnlineAppointmentBooking.Model.Appointment;

public interface AppointmentRepo
        extends JpaRepository<Appointment, Long> {

    List<Appointment> findByPatient_PatientId(Long patientId);

    List<Appointment> findBySpecializationIgnoreCase(String name);

    boolean existsByDoctorNameIgnoreCaseAndAppointmentDateAndAppointmentTimeAndStatusNot(
            String doctorName,
            LocalDate appointmentDate,
            LocalTime appointmentTime,
            String status);
}