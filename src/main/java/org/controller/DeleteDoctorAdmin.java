package org.controller;

import java.io.IOException;

import org.service.DoctorService;
import org.service.DoctorServiceImpl;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

@WebServlet("/deleteDoctor")
public class DeleteDoctorAdmin extends HttpServlet {

	@Override
	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		int id = Integer.parseInt(request.getParameter("id"));

		DoctorService service = new DoctorServiceImpl();

		boolean b = service.deleteDoctor(id);

		if (b) {
			response.getWriter().println("Doctor Deleted Successfully");
		} else {
			response.getWriter().println("Delete Failed");
		}
	}
}
