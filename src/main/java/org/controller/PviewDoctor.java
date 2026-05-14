package org.controller;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.List;

import org.model.DoctorModel;
import org.service.DoctorService;
import org.service.DoctorServiceImpl;

@WebServlet("/PviewDoctor")
public class PviewDoctor extends HttpServlet {

	@Override
	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		response.setContentType("text/html");
		PrintWriter out = response.getWriter();

		DoctorService service = new DoctorServiceImpl();
		List<DoctorModel> list = service.getAllDoctors();

		out.println("<html><head>");
		out.println("<link href='https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css' rel='stylesheet'>");

		out.println("<style>");
		out.println(".content{margin-left:240px;padding:20px;}");
		out.println("</style>");

		out.println("</head><body class='bg-light'>");

		// Dashboard include
		RequestDispatcher r = request.getRequestDispatcher("patientDashboard");
		r.include(request, response);

		// CONTENT START
		out.println("<div class='content'>");
		out.println("<h2 class='text-center text-primary mb-4'>Available Doctors</h2>");

		out.println("<div class='container'>");
		out.println("<div class='row'>");

		int count = 0;

		for (DoctorModel d : list) {

			// new row after every 3 cards
			if (count % 3 == 0) {
				out.println("</div><div class='row mt-3'>");
			}

			out.println("<div class='col-md-4 d-flex justify-content-center mb-3'>");

			out.println("<div class='card shadow p-4' style='width:290px;'>");

			out.println("<h5 class='text-primary'>" + d.getName() + "</h5>");
			out.println("<p><b>Specialist:</b> " + d.getSpecialization() + "</p>");
			out.println("<p><b>Fees:</b> ₹" + d.getFees() + "</p>");

			out.println("<a href='bookAppointmentCotro?did=" + d.getId() + "' class='btn btn-success w-100'>Book</a>");

			out.println("</div>");

			out.println("</div>");

			count++;
		}

		out.println("</div>"); // row close
		out.println("</div>"); // container

		out.println("</div>"); // content

		out.println("</body></html>");
	}
}