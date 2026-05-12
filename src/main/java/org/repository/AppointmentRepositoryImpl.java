package org.repository;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.*;

import org.DBConfig.dbconnection;
import org.model.AppointmentModel;

public class AppointmentRepositoryImpl implements AppointmentRepository {

	@Override
	public List<AppointmentModel> getAllAppointments() {
		   List<AppointmentModel> list = new ArrayList<>();

	        try {
	        	  Connection conn = dbconnection.getConnection();

	              PreparedStatement ps = conn.prepareStatement("SELECT * FROM appointment");

	              ResultSet rs = ps.executeQuery();

	            while (rs.next()) {

	                AppointmentModel a = new AppointmentModel();

	                a.setId(rs.getInt("id"));
	                a.setPatientName(rs.getString("patient_name"));
	                a.setDoctorName(rs.getString("doctor_name"));
	                a.setDate(rs.getString("date"));
	                a.setTime(rs.getString("time"));
	                a.setStatus(rs.getString("status"));

	                list.add(a);
	            }

	        } catch (Exception e) {
	            e.printStackTrace();
	        }

	        return list;
	    }
	}
	


