	package org.repository;
	
	import java.util.List;
	
	import org.model.DoctorModel;
	
	public interface DoctorRepo {
		public boolean isaddNewDoctor( DoctorModel d);
	    public List<DoctorModel> getAllDoctors();
	    
	    boolean updateDoctor(DoctorModel d);
	    boolean deleteDoctor(int did);
	    
	    
	}
