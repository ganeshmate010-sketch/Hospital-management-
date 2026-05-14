package org.repository;

import java.sql.Connection;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;
import org.DBConfig.*;

import org.model.PatientModel;
import org.service.patientService;

public class patientRepoImpl extends dbconnection implements patientRepo {

	Connection conn = dbconnection.getConnection();

	@Override
	public boolean insertpatient(PatientModel p) {

		boolean status = false;
		try {

			PreparedStatement ps = conn.prepareStatement(
					"insert into patients(pid,pname,age,gender,mobile,disease,password,role) values('0',?,?,?,?,?,?,?)");

			ps.setString(1, p.getName());
			ps.setInt(2, p.getAge());
			ps.setString(3, p.getGender());
			ps.setString(4, p.getMobile());
			ps.setString(5, p.getDisease());
			ps.setString(6, p.getPassword());
			ps.setString(7, p.getRole());

			int i = ps.executeUpdate();

			if (i > 0) {

				status = true;
			}

		} catch (Exception ex) {

			System.out.println(ex);
		}

		return status;
	}

	@Override
	public PatientModel loginPatient(String mobile, String password) {

		PatientModel p = null;

		try {

			String sql = "select * from patients where mobile=? and password=?";

			PreparedStatement ps = conn.prepareStatement(sql);

//						
//						System.out.println("mobile==="+mobile);
//						System.out.println("password==="+password);

			ps.setString(1, mobile);
			ps.setString(2, password);

			ResultSet rs = ps.executeQuery();

			System.out.println("rs===" + rs);

			if (rs.next()) {

				p = new PatientModel();

				p.setId(rs.getInt("pid"));
				p.setName(rs.getString("pname"));
				p.setAge(rs.getInt("age"));
				p.setGender(rs.getString("gender"));
				p.setMobile(rs.getString("mobile"));
				p.setDisease(rs.getString("disease"));
				p.setPassword(rs.getString("password"));
				p.setRole(rs.getString("role"));

			}

		} catch (Exception ex) {

			System.out.println(ex);
		}

		return p;
	}

	@Override
	public List<PatientModel> getAllPatient() {
		List<PatientModel> list = new ArrayList();
		try {
			stmt = conn.prepareStatement("select *from patients where role='patient' ");
			rs = stmt.executeQuery();

			while (rs.next()) {
				PatientModel p = new PatientModel();
				p.setId(rs.getInt(1));
				p.setName(rs.getString(2));
				p.setAge(rs.getInt(3));
				p.setGender(rs.getString(4));
				p.setMobile(rs.getString(5));
				p.setDisease(rs.getString(6));
				p.setPassword(rs.getString(7));
				p.setRole(rs.getString(8));
				list.add(p);

			}

		} catch (Exception ex) {
			System.out.println("Error patient view" + ex);

		}
		return list;
	}


    @Override
    public PatientModel getPatientById(int pid) {

        PatientModel patient = null;

        try {
            Connection conn = dbconnection.getConnection();

            
            PreparedStatement ps = conn.prepareStatement("SELECT * FROM patients WHERE pid = ?");
            ps.setInt(1, pid);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                patient = new PatientModel();
                patient.setId(rs.getInt("pid"));
                patient.setName(rs.getString("pname"));
                patient.setAge(rs.getInt("age"));
                patient.setGender(rs.getString("gender"));
                patient.setMobile(rs.getString("mobile"));
                patient.setDisease(rs.getString("disease"));
                patient.setPassword(rs.getString("password"));
                patient.setRole(rs.getString("role"));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return patient;
    }

	@Override
	public PatientModel getPatientById1(int id) {

        PatientModel p = null;

        try {
            Connection conn = dbconnection.getConnection();

            String sql = "SELECT * FROM patients WHERE pid=?";

            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setInt(1, id);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                p = new PatientModel();

                p.setId(rs.getInt("pid"));
                p.setName(rs.getString("pname"));
                p.setAge(rs.getInt("age"));
                p.setGender(rs.getString("gender"));
                p.setMobile(rs.getString("mobile"));
                p.setDisease(rs.getString("disease"));
                p.setPassword(rs.getString("password"));
                p.setRole(rs.getString("role"));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return p;
    }

	@Override
	public void updatePatient(PatientModel p) {
		   try {
	            Connection conn = dbconnection.getConnection();

	            String sql = "UPDATE patients SET pname=?, age=?, gender=?, mobile=?, disease=? WHERE pid=?";

	            PreparedStatement ps = conn.prepareStatement(sql);

	            ps.setString(1, p.getName());
	            ps.setInt(2, p.getAge());
	            ps.setString(3, p.getGender());
	            ps.setString(4, p.getMobile());
	            ps.setString(5, p.getDisease());
	            ps.setInt(6, p.getId());

	            ps.executeUpdate();

	        } catch (Exception e) {
	            e.printStackTrace();
	        }
	    
	}
}