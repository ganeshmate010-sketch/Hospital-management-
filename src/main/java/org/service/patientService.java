package org.service;

import java.util.List;

import org.model.PatientModel;

public interface patientService {

	public boolean registerPatient(PatientModel p);
	public PatientModel loginPatient(
			String mobile,
			String password);
	List<PatientModel>getAllpatient();
	
	

}
