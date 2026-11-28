
package com.Appointment.OnlineAppointmentBooking.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.Appointment.OnlineAppointmentBooking.Model.Patient;
import com.Appointment.OnlineAppointmentBooking.Repository.PatientRepo;

@Service
public class PatientServiceImpl implements PatientService {

    @Autowired
    private PatientRepo patientRepo;

    @Override
    public Patient registerPatient(Patient patient) {

        return patientRepo.save(patient);
    }

    @Override
    public List<Patient> getAllPatients() {

        return patientRepo.findAll();
    }

    @Override
    public Patient getPatientId(Long id) {

        return patientRepo.findById(id)
                .orElseThrow(() ->
                new RuntimeException("Patient not found with ID: " + id));
    }

    @Override
    public Patient updatePatient(Long id, Patient patient) {

        Patient existingPatient = patientRepo.findById(id)
                .orElseThrow(() ->
                new RuntimeException("Patient not found with ID: " + id));

        existingPatient.setPatientName(patient.getPatientName());
        existingPatient.setEmail(patient.getEmail());
        existingPatient.setPassword(patient.getPassword());
        existingPatient.setPhoneNumber(patient.getPhoneNumber());
        existingPatient.setAge(patient.getAge());
        existingPatient.setGender(patient.getGender());

        return patientRepo.save(existingPatient);
    }

    @Override
    public void deletePatient(Long id) {

        Patient existingPatient = patientRepo.findById(id)
                .orElseThrow(() ->
                new RuntimeException("Patient not found with ID: " + id));

        patientRepo.delete(existingPatient);
    }
}
