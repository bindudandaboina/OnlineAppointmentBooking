
package com.Appointment.OnlineAppointmentBooking.Service;

import java.time.LocalDate;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.Appointment.OnlineAppointmentBooking.Exception.ResourceNotFoundException;
import com.Appointment.OnlineAppointmentBooking.Model.Appointment;
import com.Appointment.OnlineAppointmentBooking.Model.Patient;
import com.Appointment.OnlineAppointmentBooking.Repository.AppointmentRepo;
import com.Appointment.OnlineAppointmentBooking.Repository.PatientRepo;

@Service
public class AppointmentServiceImpl implements AppointmentService {

    @Autowired
    private AppointmentRepo appointmentRepo;

    @Autowired
    private PatientRepo patientRepo;

    @Override
    public Appointment bookAppointment(Appointment appointment) {

        Long patientId = appointment.getPatient().getPatientId();

        Patient patient = patientRepo.findById(patientId)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Patient not found with ID: " + patientId));

        if (appointment.getAppointmentDate() == null ||
            appointment.getAppointmentTime() == null) {

            throw new IllegalArgumentException(
                    "Appointment date and time are required");
        }

        if (appointment.getAppointmentDate().isBefore(LocalDate.now())) {
            throw new IllegalArgumentException(
                    "Past date appointments are not allowed");
        }

        boolean alreadyBooked =
                appointmentRepo
                .existsByDoctorNameIgnoreCaseAndAppointmentDateAndAppointmentTimeAndStatusNot(
                        appointment.getDoctorName(),
                        appointment.getAppointmentDate(),
                        appointment.getAppointmentTime(),
                        "cancelled");

        if (alreadyBooked) {
            throw new IllegalArgumentException(
                    "Doctor already has an appointment at this time");
        }

        appointment.setPatient(patient);
        appointment.setStatus("pending");

        return appointmentRepo.save(appointment);
    }

    @Override
    public List<Appointment> getAllAppointment() {
        return appointmentRepo.findAll();
    }

    @Override
    public Appointment getAppoinmentById(Long id) {

        return appointmentRepo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Appointment not found with ID: " + id));
    }

    @Override
    public List<Appointment> getAppointmentByPatient(Long patientId) {

        if (!patientRepo.existsById(patientId)) {
            throw new ResourceNotFoundException(
                    "Patient not found with ID: " + patientId);
        }

        return appointmentRepo.findByPatient_PatientId(patientId);
    }

    @Override
    public List<Appointment> getAppointmentBySpecialization(String name) {

        return appointmentRepo.findBySpecializationIgnoreCase(name);
    }

    @Override
    public Appointment updateAppointmentStatus(Long id, String status) {

        Appointment appointment = getAppoinmentById(id);

        if (appointment.getStatus().equalsIgnoreCase("cancelled")) {
            throw new IllegalArgumentException(
                    "Cancelled appointments cannot be updated");
        }

        String normalizedStatus = status.toLowerCase();

        if (!List.of("pending", "confirmed", "completed")
                .contains(normalizedStatus)) {

            throw new IllegalArgumentException(
                    "Invalid appointment status");
        }

        appointment.setStatus(normalizedStatus);

        return appointmentRepo.save(appointment);
    }

    @Override
    public Appointment cancelAppointment(Long id) {

        Appointment appointment = getAppoinmentById(id);

        if (appointment.getStatus().equalsIgnoreCase("completed")) {
            throw new IllegalArgumentException(
                    "Completed appointments cannot be cancelled");
        }

        appointment.setStatus("cancelled");

        return appointmentRepo.save(appointment);
    }
}
