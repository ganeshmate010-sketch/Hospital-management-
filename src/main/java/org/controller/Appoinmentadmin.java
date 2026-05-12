package org.controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.List;

import org.model.AppointmentModel;
import org.service.*;



@WebServlet("/Appoinmentadmin")
public class Appoinmentadmin extends HttpServlet {
	
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		  response.setContentType("text/html");
	        PrintWriter out = response.getWriter();

	        AppointmentService service = new AppointmentServiceImpl();
	        
	        List<AppointmentModel> list = service.getAllAppointments();

	        out.println("<html><body>");
	        out.println("<h2>All Appointments</h2>");

	        out.println("<table border='1'>");
	        out.println("<tr><th>ID</th><th>Patient</th><th>Doctor</th><th>Date</th><th>Status</th></tr>");

	        for (AppointmentModel a : list) {
	            out.println("<tr>");
	            out.println("<td>" + a.getId() + "</td>");
	            out.println("<td>" + a.getPatientName() + "</td>");
	            out.println("<td>" + a.getDoctorName() + "</td>");
	            out.println("<td>" + a.getDate() + "</td>");
	            out.println("<td>" + a.getStatus() + "</td>");
	            out.println("</tr>");
	        }

	        out.println("</table>");
	        out.println("</body></html>");
	}

	
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		doGet(request, response);
	}

}
