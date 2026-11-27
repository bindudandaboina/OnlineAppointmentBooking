package com.Appointment.OnlineAppointmentBooking.Model;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name="patient")
@Setter
@Getter
public class Patient {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long patientId;
	private String patientName;
	@Column(unique=true)
	private String email;
	private String password;
	private String phoneNumber;
	private Integer age;
	private String gender;
	
	@OneToMany(mappedBy="patient",cascade=CascadeType.ALL)
@JsonIgnore 
private List<Appointment> appointments;
}
