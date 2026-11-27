package com.Appointment.OnlineAppointmentBooking.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.Appointment.OnlineAppointmentBooking.Model.Appointment;
import com.Appointment.OnlineAppointmentBooking.Service.AppointmentService;

@RestController
@RequestMapping("/appointment")
public class AppointmentController {
@Autowired
	private AppointmentService appointmentService;
@PostMapping("/book")
public Appointment bookAppointment(@RequestBody Appointment appointment) {
	return appointmentService.bookAppointment(appointment);
}

@GetMapping("/getAll")
public  List<Appointment> getAllAppointments(){
	return appointmentService.getAllAppointment();
}

@GetMapping("/getById/{id}")
public Appointment getAppointmentById(@PathVariable Long id) {
	return appointmentService.getAppoinmentById(id);
}


@GetMapping("/getByPatient/{id}")
public List<Appointment> getAppointmentsByPatient(
        @PathVariable Long id) {

    return appointmentService.getAppointmentByPatient(id);
}
@GetMapping("/getBySpecialization/{name}")
public List<Appointment> getBySpecialization(@PathVariable String name){
	return appointmentService.getAppointmentBySpecialization(name);
}

@PutMapping("/updateStatus/{id}")
public Appointment  updateStatus(@PathVariable Long id,@RequestParam String status) {
	return appointmentService.updateAppointmentStatus(id, status);
}
@PutMapping("/cancel/{id}")
public Appointment cancelAppointment(@PathVariable Long id) {
	return appointmentService.cancelAppointment(id);
			
}
}
