package org.service;

import java.util.List;

import org.model.DoctorModel;
import org.repository.DoctorRepo;
import org.repository.DoctorRepoImpl;

public class DoctorServiceImpl implements DoctorService {
	DoctorRepo doctorrepo = new DoctorRepoImpl();

	@Override
	public boolean addDoctor(DoctorModel d) {

		return doctorrepo.isaddNewDoctor(d);
	}

	@Override
	public List<DoctorModel> getAllDoctor() {

		return doctorrepo.getAllDoctors();
	}

	

	@Override
	public boolean updateDoctor(DoctorModel d) {
		
		return doctorrepo.updateDoctor(d);
	}

	@Override
	public boolean deleteDoctor(int id) {
		
		return doctorrepo.deleteDoctor(id);
	}

	@Override
	public List<DoctorModel> getAllDoctors() {
		  return doctorrepo.getAllDoctors();
	}

}
