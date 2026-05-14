package org.controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

import org.model.PatientModel;
import org.service.patientService;
import org.service.patientServiceImpl;

/**
 * Servlet implementation class UpdateProfile
 */
@WebServlet("/UpdateProfile")
public class UpdateProfile extends HttpServlet {
	
	 protected void doPost(HttpServletRequest request, HttpServletResponse response)
	            throws IOException {

	        int id = Integer.parseInt(request.getParameter("id"));
	        String name = request.getParameter("name");
	        int age = Integer.parseInt(request.getParameter("age"));
	        String gender = request.getParameter("gender");
	        String mobile = request.getParameter("mobile");
	        String disease = request.getParameter("disease");

	        PatientModel p = new PatientModel();
	        p.setId(id);
	        p.setName(name);
	        p.setAge(age);
	        p.setGender(gender);
	        p.setMobile(mobile);
	        p.setDisease(disease);

	        patientService service = new patientServiceImpl();
	        service.updatePatient(p);

	        response.sendRedirect("ProfileContr");
	    }
	
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		doGet(request, response);
	}

}
