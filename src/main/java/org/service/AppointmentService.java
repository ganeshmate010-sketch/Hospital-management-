package org.service;

import java.util.List;

import org.model.AppointmentModel;

public interface AppointmentService {
	boolean saveAppointment(AppointmentModel a);
	
	 List<AppointmentModel> getAllAppointments();
	 
	 List<AppointmentModel> getAppointmentsByPatient(int pid);
	 void bookAppointment(AppointmentModel a);

	    List<AppointmentModel> getPatientAppointments(int pid);
	    
	    List<AppointmentModel> getAppointmentsByDoctorId(int did);
	    void updateStatus(int aid, String status);
	 
}
