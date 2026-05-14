package org.service;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import org.DBConfig.dbconnection;
import org.model.AppointmentModel;
import org.repository.*;

public class AppointmentServiceImpl extends dbconnection implements AppointmentService{
	  AppointmentRepository repo = new AppointmentRepositoryImpl();
	@Override
	public List<AppointmentModel> getAllAppointments() {
	    return repo.getAllAppointments();
	}
	
	@Override
	public boolean saveAppointment(AppointmentModel a) {
		return repo.saveAppointment(a);	
		}
	@Override
	public List<AppointmentModel> getAppointmentsByPatient(int pid) {
		return repo.getAppointmentsByPatient(pid);
	}

	@Override
	public void bookAppointment(AppointmentModel a) {
		  repo.saveAppointment(a);
		
	}

	@Override
	public List<AppointmentModel> getPatientAppointments(int pid) {
		  return repo.getAppointmentsByPatientId(pid);
	}

	@Override
	public List<AppointmentModel> getAppointmentsByDoctorId(int did) {
        return repo.getAppointmentsByDoctorId(did);
    
	}

	

	@Override
	public void updateStatus(int aid, String status) {

        repo.updateStatus(aid, status);
		
	}
	
}
