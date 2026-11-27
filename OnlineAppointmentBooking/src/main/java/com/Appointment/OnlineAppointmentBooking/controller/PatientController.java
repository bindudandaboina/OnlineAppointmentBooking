package com.Appointment.OnlineAppointmentBooking.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.Appointment.OnlineAppointmentBooking.Model.Patient;
import com.Appointment.OnlineAppointmentBooking.Service.PatientService;

@RestController
@RequestMapping("/patient")
public class PatientController {
	@Autowired
	private PatientService patientService;
	
	@PostMapping("/register")
	public Patient registerPatient(@RequestBody Patient patient) {
		return patientService.registerPatient(patient);
	}
	
	@GetMapping("/getPatients")
	public List<Patient> getAllPatients(){
		return patientService.getAllPatients();
	}
	
	@GetMapping("/getPatient/{id}")
	public Patient getPatientById(@PathVariable Long id) {
		return patientService.getPatientId(id);
	}
	
	@PutMapping("/update/{id}")
	public Patient updatePatient(@PathVariable Long id,@RequestBody Patient patient) {
		return patientService.updatePatient(id, patient);
	}
	
	@DeleteMapping("/delete/{id}")
	public  String deletePatient(@PathVariable Long id) {
	patientService.deletePatient(id);	
	
	return "patient deleted successfully";
	}
	
	
}
