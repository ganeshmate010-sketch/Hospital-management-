package org.controller;

import java.io.IOException;

import org.model.PatientModel;
import org.service.*;


import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/register")

public class PRegiContro extends HttpServlet {

	@Override
	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		String name = request.getParameter("name");
		int age = Integer.parseInt(request.getParameter("age"));
		String gender = request.getParameter("gender");
		String mobile = request.getParameter("mobile");
		String disease = request.getParameter("disease");
		String password = request.getParameter("password");
		String role="patient";
		

		PatientModel p = new PatientModel(0, name, age, gender, mobile, disease, password,role);
   
		patientService ps = new patientServiceImpl();

		boolean b = ps.registerPatient(p);
		

		if (b) {
			
			response.sendRedirect("Login.html");
		} else {

			response.getWriter().println("Registration Failed");
		}
	}

}
