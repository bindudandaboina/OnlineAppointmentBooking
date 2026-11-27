package com.Appointment.OnlineAppointmentBooking.Service;

import java.util.List;

import com.Appointment.OnlineAppointmentBooking.Model.Patient;

public interface PatientService {
	Patient registerPatient(Patient patient);

	List<Patient> getAllPatients();

	Patient getPatientId(Long id);

	Patient updatePatient(Long id, Patient patient);

	void deletePatient(Long id);
}
