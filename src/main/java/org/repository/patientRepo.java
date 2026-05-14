package org.repository;

import java.util.List;

import org.model.PatientModel;
import org.service.*;

public interface patientRepo {

	public boolean insertpatient(PatientModel p);
	public PatientModel loginPatient(
			String mobile,
			String password);
	
	public List<PatientModel>getAllPatient();
	
	
	  PatientModel getPatientById(int pid);
	  //=====Update Patient Profile===//
	    PatientModel getPatientById1(int id);

	    void updatePatient(PatientModel p);
	
}
