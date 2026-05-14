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

		if (p != null) {

		    HttpSession session = request.getSession();

		    session.setAttribute("role", p.getRole());

		    // ADMIN / DOCTOR
		    if (p.getRole().equals("admin")) {

		        session.setAttribute("did", p.getId());

		        response.sendRedirect("AdminDashboard.html");
		    }

		    // PATIENT
		    else {

		        session.setAttribute("pid", p.getId());

		        response.sendRedirect("patientDashboard");
		    }
		}

		else {

			response.getWriter().println("<h1>Invalid Mobile or Password</h1>");
		}
	}

	@Override
	protected void doGet(HttpServletRequest request,

			HttpServletResponse response)

			throws ServletException, IOException {

		doPost(request, response);
	}
}