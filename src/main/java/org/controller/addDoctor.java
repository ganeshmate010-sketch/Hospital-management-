package org.controller;

import java.io.IOException;
import java.io.PrintWriter;

import org.model.DoctorModel;
import org.service.DoctorService;
import org.service.DoctorServiceImpl;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/addDoctor")
public class addDoctor extends HttpServlet {

	@Override
	protected void doGet(HttpServletRequest request,
	        HttpServletResponse response)
	        throws ServletException, IOException {

	    response.setContentType("text/html");
	    PrintWriter out = response.getWriter();

	    out.println("<body style='background:#f1f1f1;'>");

	    out.println("<div style='margin-left:320px; padding:30px;'>");
	    out.println("<div class='card shadow p-4' style='width:500px;'>");

	    out.println("<h2 class='text-center text-primary mb-4'>Add Doctor</h2>");

	    // FORM
	    out.println("<form action='addDoctor' method='post'>");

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

	    out.println("<button type='submit' class='btn btn-primary w-100'>Add Doctor</button>");

	    out.println("</form>");
	    out.println("</div>");
	    out.println("</div>");

	    // show message if available
	    String msg = (String) request.getSession().getAttribute("msg");
	    if (msg != null) {
	        out.println("<div class='text-center'>" + msg + "</div>");
	        request.getSession().removeAttribute("msg");
	    }

	    out.println("</body>");
	}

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

		    if (b) {
		        request.getSession().setAttribute("msg",
		            "<div class='alert alert-success text-center'>Doctor Added Successfully ✔</div>");
		    } else {
		        request.getSession().setAttribute("msg",
		            "<div class='alert alert-danger text-center'>Failed To Add Doctor ❌</div>");
		    }

		    // 🔴 IMPORTANT: redirect back to GET
		    response.sendRedirect("AdminDashboard.html");
		

	}
}