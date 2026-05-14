package org.repository;

import org.model.DoctorModel;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.util.ArrayList;
import java.util.List;

import org.DBConfig.*;

public class DoctorRepoImpl extends dbconnection implements DoctorRepo {

	public DoctorRepoImpl() {

		conn = getConnection();
	}

	@Override
	public boolean isaddNewDoctor(DoctorModel d) {
		try {
			stmt = conn.prepareStatement("insert into doctor values(0,?,?,?,?,?)");
//			System.out.println(conn);
			stmt.setString(1, d.getName());
			stmt.setString(2, d.getSpecialization());
			stmt.setString(3, d.getMobile());
			stmt.setString(4, d.getEmail());
			stmt.setDouble(5, d.getFees());
			int value = stmt.executeUpdate();

			return value > 0 ? true : false;

		} catch (Exception ex) {
			System.out.println("erro" + ex);

		}
		return false;
	}

	@Override
	public List<DoctorModel> getAllDoctors() {

		List<DoctorModel> list = new ArrayList<>();

		try {
			stmt = conn.prepareStatement("select * from doctor");
			rs = stmt.executeQuery();

			while (rs.next()) {

				DoctorModel d = new DoctorModel();

				d.setId(rs.getInt(1));
				d.setName(rs.getString(2));
				d.setSpecialization(rs.getString(3));
				d.setMobile(rs.getString(4));
				d.setEmail(rs.getString(5));
				d.setFees(rs.getInt(6));

				list.add(d);
			}
		} catch (Exception ex) {
			System.out.println("error of view" + ex);

		}
		return list;

	}

	@Override
	public boolean updateDoctor(DoctorModel d) {
	
	    try {

	        Connection conn = dbconnection.getConnection();

	        PreparedStatement stmt = conn.prepareStatement(
	            "update doctor set dname=?, Specialization=?, mobile=?, email=?, fees=? where did=?"
	        );

	        stmt.setString(1, d.getName());
	        stmt.setString(2, d.getSpecialization());
	        stmt.setString(3, d.getMobile());
	        stmt.setString(4, d.getEmail());
	        stmt.setInt(5, d.getFees());
	        stmt.setInt(6, d.getId());

	        int value = stmt.executeUpdate();

	        return value > 0 ? true:false;

	    } catch (Exception e) {

	        e.printStackTrace();
	    }

	    return false;
	}
	@Override
	public boolean deleteDoctor(int id) {

		boolean status = false;

		try {

			PreparedStatement ps =
			conn.prepareStatement("delete from doctor where did=?");

			ps.setInt(1, id);

			int i = ps.executeUpdate();

			if (i > 0) {

				status = true;
			}

		} catch (Exception e) {

			e.printStackTrace();
		}

		return status;
	}
}
