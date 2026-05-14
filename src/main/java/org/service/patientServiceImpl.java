package org.service;

import java.util.List;

import org.model.PatientModel;
import org.repository.patientRepo;
import org.repository.patientRepoImpl;

public class patientServiceImpl implements patientService {

	patientRepo pd = new patientRepoImpl();

	@Override
	public boolean registerPatient(PatientModel p) {

		return pd.insertpatient(p);
	}

	@Override
	public PatientModel loginPatient(String mobile, String password) {
		return pd.loginPatient(
				mobile,
				password);
	}

	@Override
	public List<PatientModel> getAllpatient() {
		
		return pd.getAllPatient();
	}

	@Override
	public PatientModel getPatientById(int pid) {
		
		return pd.getPatientById(pid);
	}

	@Override
	public PatientModel getPatientById1(int id) {
		 return pd.getPatientById(id);
		
	}

	@Override
	public void updatePatient(PatientModel p) {
		 pd.updatePatient(p);
		
	}

}
