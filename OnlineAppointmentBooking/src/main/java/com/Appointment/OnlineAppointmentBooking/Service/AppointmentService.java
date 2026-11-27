package com.Appointment.OnlineAppointmentBooking.Service;

import java.util.List;

import com.Appointment.OnlineAppointmentBooking.Model.Appointment;

public interface AppointmentService {
	Appointment bookAppointment(Appointment appointment);

	List<Appointment> getAllAppointment();

	Appointment getAppoinmentById(Long id);

	List<Appointment> getAppointmentByPatient(Long PatientId);

	List<Appointment> getAppointmentBySpecialization(String name);

	Appointment updateAppointmentStatus(Long id, String status);

	Appointment cancelAppointment(Long id);
}
