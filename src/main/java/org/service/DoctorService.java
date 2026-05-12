package org.service;

import java.util.List;

import org.model.DoctorModel;

public interface DoctorService {
	boolean addDoctor(DoctorModel d);

	List<DoctorModel> getAllDoctor();

	 boolean updateDoctor(DoctorModel d);
	    boolean deleteDoctor(int id);
	    
}
