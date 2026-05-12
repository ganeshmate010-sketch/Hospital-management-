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

@WebServlet("/addDoctor")
public class addDoctor extends HttpServlet {

	@Override
	protected void doGet(HttpServletRequest request,
	        HttpServletResponse response)
	        throws ServletException, IOException {

	    response.setContentType("text/html");

	    PrintWriter out = response.getWriter();
 
  
	    out.println("<body style='background:#f1f1f1;'>");

	
	 RequestDispatcher r =
	 request.getRequestDispatcher("AdminDashboard.html");

	 r.include(request, response);

	 // Form container
	 out.println("<div style='margin-left:320px; padding:30px;'>");

	 out.println("<div class='card shadow p-4' style='width:500px;'>");

	 out.println("<h2 class='text-center text-primary mb-4'>Add Doctor</h2>");

	 out.println("<form action='addDoctor' method='post'>");

	 // Doctor Name
	 out.println("<div class='mb-3'>");
	 out.println("<label class='form-label'>Doctor Name</label>");
	 out.println("<input type='text' name='dname' class='form-control' required>");
	 out.println("</div>");

	 // Specialization
	 out.println("<div class='mb-3'>");
	 out.println("<label class='form-label'>Specialization</label>");
	 out.println("<input type='text' name='specialization' class='form-control' required>");
	 out.println("</div>");

	 // Mobile
	 out.println("<div class='mb-3'>");
	 out.println("<label class='form-label'>Mobile</label>");
	 out.println("<input type='text' name='mobile' class='form-control' required>");
	 out.println("</div>");

	 // Email
	 out.println("<div class='mb-3'>");
	 out.println("<label class='form-label'>Email</label>");
	 out.println("<input type='email' name='email' class='form-control' required>");
	 out.println("</div>");

	 // Fees
	 out.println("<div class='mb-3'>");
	 out.println("<label class='form-label'>Fees</label>");
	 out.println("<input type='number' name='fees' class='form-control' required>");
	 out.println("</div>");

	 // Button
	 out.println("<div class='d-grid'>");
	 out.println("<button type='submit' class='btn btn-primary'>Add Doctor</button>");
	 out.println("</div>");

	 out.println("</form>");

	 out.println("</div>");

	 out.println("</div>");

	 out.println("</div>");
	 out.println("</body>");
	
	
	 
	  
	}		// ================= INSERT DATA =================
	@Override
	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		String name = request.getParameter("dname");

		String specialization = request.getParameter("specialization");
		String mobile = request.getParameter("mobile");
		String email = request.getParameter("email");
		int fees = Integer.parseInt(request.getParameter("fees"));

		DoctorModel d = new DoctorModel(0, name, specialization, mobile, email, fees);
		DoctorService service = new DoctorServiceImpl();

		boolean b = service.addDoctor(d);

		response.setContentType("text/html");

		PrintWriter out = response.getWriter();

		

		out.println("<title>Doctor Result</title>");

		out.println("<link href='https://cdn.jsdelivr.net/npm/bootstrap@5.0.2/dist/css/bootstrap.min.css' rel='stylesheet'>");

	

		out.println("<body style='background:#f4f6f9;'>");

		// Dashboard Include
		RequestDispatcher r =
		request.getRequestDispatcher("AdminDashboard.html");

		r.include(request, response);

		// Right Side Content
		out.println("<div style='margin-left:320px; padding:40px;'>");

		out.println("<div class='card shadow p-4 text-center' style='width:500px;'>");

		if (b) {

		    out.println("<h3 class='text-success'>Doctor Added Successfully ✔</h3>");

		    out.println("<a href='addDoctor' class='btn btn-primary mt-3'>Add Another Doctor</a>");

		    out.println("<a href='viewDoctors' class='btn btn-success mt-3 ms-2'>View Doctors</a>");

		} else {

		    out.println("<h3 class='text-danger'>Failed To Add Doctor ❌</h3>");

		    out.println("<a href='addDoctor' class='btn btn-danger mt-3'>Try Again</a>");
		}

		out.println("</div>");

		out.println("</div>");

		out.println("</body>");


}
}
