package org.controller;
import java.io.IOException;
import java.io.PrintWriter;

import org.model.DoctorModel;
import org.service.DoctorService;
import org.service.DoctorServiceImpl;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

@WebServlet("/updateDoctor")
public class updateDoctor extends HttpServlet {

	@Override
	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		response.setContentType("text/html");

		PrintWriter out = response.getWriter();

		out.println("<!DOCTYPE html>");
		out.println("<html>");
		out.println("<head>");
		out.println("<meta charset='UTF-8'>");
		out.println("<title>Update Doctor</title>");

		out.println("<link href='https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css' rel='stylesheet'>");

		out.println("</head>");
		out.println("<body>");

		out.println("<div class='container mt-5'>");

		out.println("<div class='row'>");
		out.println("<div class='col-md-6 offset-md-3'>");

		out.println("<div class='card shadow'>");

		out.println("<div class='card-header text-center'>");
		out.println("<h3>Update Doctor</h3>");
		out.println("</div>");

		out.println("<div class='card-body'>");

		out.println("<form action='updateDoctor' method='post'>");

		out.println("<div class='mb-3'>");
		out.println("<label>Doctor ID</label>");
		out.println("<input type='number' name='did' class='form-control' required>");
		out.println("</div>");

		out.println("<div class='mb-3'>");
		out.println("<label>Doctor Name</label>");
		out.println("<input type='text' name='dname' class='form-control' required>");
		out.println("</div>");

		out.println("<div class='mb-3'>");
		out.println("<label>Specialization</label>");
		out.println("<input type='text' name='specialization' class='form-control' required>");
		out.println("</div>");

		out.println("<div class='mb-3'>");
		out.println("<label>Mobile</label>");
		out.println("<input type='text' name='mobile' class='form-control' required>");
		out.println("</div>");

		out.println("<div class='mb-3'>");
		out.println("<label>Email</label>");
		out.println("<input type='email' name='email' class='form-control' required>");
		out.println("</div>");

		out.println("<div class='mb-3'>");
		out.println("<label>Fees</label>");
		out.println("<input type='number' name='fees' class='form-control' required>");
		out.println("</div>");

		out.println("<div class='text-center'>");
		out.println("<button type='submit' class='btn btn-primary'>Update Doctor</button>");
		out.println("</div>");

		out.println("</form>");

		out.println("</div>");
		out.println("</div>");
		out.println("</div>");
		out.println("</div>");
		out.println("</div>");

		out.println("</body>");
		out.println("</html>");
	}

	@Override
	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		String did = request.getParameter("did");
		String name = request.getParameter("dname");
		String specialization = request.getParameter("specialization");
		String mobile = request.getParameter("mobile");
		String email = request.getParameter("email");
		String sfees = request.getParameter("fees");

		int id = Integer.parseInt(did);
		int fees = Integer.parseInt(sfees);
		
		
		
		System.out.println(did);
		System.out.println(name);
		System.out.println(specialization);
		System.out.println(mobile);
		System.out.println(email);
		System.out.println(fees);
		

		DoctorModel d = new DoctorModel(id, name, specialization, mobile, email, fees);

		DoctorService service = new DoctorServiceImpl();

		boolean b = service.updateDoctor(d);
		System.out.println(b);

		if (b) {

			RequestDispatcher r = request.getRequestDispatcher("viewDoctor");
			r.forward(request, response);

		} else {

			response.getWriter().println("Doctor Update Failed");
		}
	}
}