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

	
}
