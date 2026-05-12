package org.controller;

import jakarta.servlet.ServletException;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;

import org.model.PatientModel;
import org.service.patientService;
import org.service.patientServiceImpl;

@WebServlet("/loginContro")

public class loginContro extends HttpServlet {

	@Override
	protected void doPost(HttpServletRequest request,

			HttpServletResponse response)

			throws ServletException, IOException {

		response.setContentType("text/html");

		String mobile = request.getParameter("mobile");

		String password = request.getParameter("password");

		patientService ps = new patientServiceImpl();

		PatientModel p = ps.loginPatient(mobile, password);

//		System.out.println("p==="+p);

		if (p != null) {

			HttpSession session = request.getSession();

			session.setAttribute("user", p);

			session.setAttribute("mobile", mobile);

			if (p.getRole().equals("admin")) {

				response.sendRedirect("AdminDashboard.html");
			} else {

				response.sendRedirect("PatientDashboard.html");
			}
		} else {

			response.getWriter().println("Invalid Mobile or Password");
		}
		
	}
	 @Override
	    protected void doGet(
	    HttpServletRequest request,

	    HttpServletResponse response)

	    throws ServletException, IOException {

	        doPost(request, response);
	    }
}
