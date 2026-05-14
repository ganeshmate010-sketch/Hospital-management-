package org.repository;

import java.util.List;

import org.model.AppointmentModel;

public interface AppointmentRepository {
	boolean saveAppointment(AppointmentModel a);

	   List<AppointmentModel> getAllAppointments();
	   List<AppointmentModel> getAppointmentsByPatient(int pid);
	   
	   void saveAppointment1(AppointmentModel a);

	    List<AppointmentModel> getAppointmentsByPatientId(int pid);
//========DoctorUpdateStstatus=====
	    List<AppointmentModel> getAppointmentsByDoctorId(int did);

	    void updateStatus(int aid, String status);

}


	
	   

