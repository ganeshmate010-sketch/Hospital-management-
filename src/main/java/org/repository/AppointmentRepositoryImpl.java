package org.repository;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.*;

import org.DBConfig.dbconnection;
import org.model.AppointmentModel;

public class AppointmentRepositoryImpl extends dbconnection implements AppointmentRepository {
	Connection conn = dbconnection.getConnection();
	@Override
	public List<AppointmentModel> getAllAppointments() {
		List<AppointmentModel> list = new ArrayList<>();

		try {
			Connection conn = dbconnection.getConnection();

			PreparedStatement ps = conn.prepareStatement("SELECT * FROM appointments");

			ResultSet rs = ps.executeQuery();

			while (rs.next()) {

				AppointmentModel a = new AppointmentModel();
				a.setAid(rs.getInt("aid"));
				a.setPid(rs.getInt("pid"));
			
				a.setAdate(rs.getString("adate"));
				a.setSlotTime(rs.getString("slot_time"));
				a.setSymptoms(rs.getString("symptoms"));
				a.setStatus(rs.getString("status"));
				
				list.add(a);
			}

		} catch (Exception e) {
			e.printStackTrace();
		}

		return list;
	}



	@Override
	public boolean saveAppointment(AppointmentModel a) {

		boolean f = false;

		try {

			PreparedStatement ps = conn.prepareStatement(
				"INSERT INTO appointments(pid,did,adate,slot_time,symptoms,status) VALUES(?,?,?,?,?,?)"
			);

			ps.setInt(1, a.getPid());
			ps.setInt(2, a.getDid());
			ps.setString(3, a.getAdate());
			ps.setString(4, a.getSlotTime());
			ps.setString(5, a.getSymptoms());
			ps.setString(6, a.getStatus());

			f = ps.executeUpdate() > 0;

		} catch (Exception e) {
			e.printStackTrace();
		}

		return f;
	}

	@Override
	public List<AppointmentModel> getAppointmentsByPatient(int pid) {

		List<AppointmentModel> list = new ArrayList<>();

		try {

			PreparedStatement ps = conn.prepareStatement(
				"SELECT * FROM appointments WHERE pid=?"
			);

			ps.setInt(1, pid);

			ResultSet rs = ps.executeQuery();

			while (rs.next()) {

				AppointmentModel a = new AppointmentModel();

				a.setAid(rs.getInt("aid"));
				a.setPid(rs.getInt("pid"));
				a.setDid(rs.getInt("did"));
				a.setAdate(rs.getString("adate"));
				a.setSlotTime(rs.getString("slot_time"));
				a.setSymptoms(rs.getString("symptoms"));
				a.setStatus(rs.getString("status"));

				list.add(a);
			}

		} catch (Exception e) {
			e.printStackTrace();
		}

		return list;
	}



	@Override
	public void saveAppointment1(AppointmentModel a) {

        try {
            Connection conn = dbconnection.getConnection();

            String sql = "INSERT INTO appointments(pid,did,adate,slot_time,symptoms,status) VALUES(?,?,?,?,?,?)";

            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setInt(1, a.getPid());
            ps.setInt(2, a.getDid());
            ps.setDate(3, java.sql.Date.valueOf(a.getAdate()));
            ps.setString(4, a.getSlotTime());
            ps.setString(5, a.getSymptoms());
            ps.setString(6, a.getStatus());

            ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
		
	



	@Override
	public List<AppointmentModel> getAppointmentsByPatientId(int pid) {
		  List<AppointmentModel> list = new ArrayList<>();

	        try {
	            Connection conn = dbconnection.getConnection();

	          
	            PreparedStatement ps = conn.prepareStatement("SELECT * FROM appointments WHERE pid=?");
	            ps.setInt(1, pid);

	            ResultSet rs = ps.executeQuery();

	            while (rs.next()) {

	                AppointmentModel a = new AppointmentModel();

	                a.setAid(rs.getInt("aid"));
	                a.setPid(rs.getInt("pid"));
	                a.setDid(rs.getInt("did"));
	                a.setAdate(rs.getDate("adate").toString());
	                a.setSlotTime(rs.getString("slot_time"));
	                a.setSymptoms(rs.getString("symptoms"));
	                a.setStatus(rs.getString("status"));

	                list.add(a);
	            }

	        } catch (Exception e) {
	            e.printStackTrace();
	        }

	        return list;
	    }



	@Override
	public List<AppointmentModel> getAppointmentsByDoctorId(int did) {
		 List<AppointmentModel> list = new ArrayList<>();

	        try {
	            Connection conn = dbconnection.getConnection();

	            String sql = "SELECT * FROM appointments WHERE did=?";

	            PreparedStatement ps = conn.prepareStatement(sql);
	            ps.setInt(1, did);

	            ResultSet rs = ps.executeQuery();

	            while (rs.next()) {

	                AppointmentModel a = new AppointmentModel();

	                a.setAid(rs.getInt("aid"));
	                a.setPid(rs.getInt("pid"));
	                a.setDid(rs.getInt("did"));
	                a.setAdate(rs.getDate("adate").toString());
	                a.setSlotTime(rs.getString("slot_time"));
	                a.setSymptoms(rs.getString("symptoms"));
	                a.setStatus(rs.getString("status"));

	                list.add(a);
	            }

	        } catch (Exception e) {
	            e.printStackTrace();
	        }

	        return list;
	    }


	@Override
	public void updateStatus(int aid, String status) {
		 try {
	            Connection conn = dbconnection.getConnection();

	            String sql = "UPDATE appointments SET status=? WHERE aid=?";

	            PreparedStatement ps = conn.prepareStatement(sql);

	            ps.setString(1, status);
	            ps.setInt(2, aid);

	            ps.executeUpdate();

	        } catch (Exception e) {
	            e.printStackTrace();
	        }
	}

	
}