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
	
	@WebServlet("/viewDoctor")
	public class viewDoctor extends HttpServlet {
		private static final long serialVersionUID = 1L;
	
		protected void doGet(HttpServletRequest request, HttpServletResponse response)
				throws ServletException, IOException {
	
			response.setContentType("text/html");
	
			DoctorService service = new DoctorServiceImpl();
	
			List<DoctorModel> list = service.getAllDoctor();
	
			PrintWriter out = response.getWriter();
	
		
	
			out.println(
					"<link href='https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css' rel='stylesheet'>");
	
			out.println("<div  class='container mt-4'>");
	
			out.println("<h2 class='text-center text-primary mb-4'>Doctor List</h2>");
	
			out.println("<table class='table table-bordered table-striped table-hover text-center'>");
	
			out.println("<thead class='table-dark'>");
			out.println("<tr>");
			out.println("<th>ID</th>");
			out.println("<th>Name</th>");
			out.println("<th>Specialization</th>");
			out.println("<th>Mobile</th>");
			out.println("<th>Email</th>");
			out.println("<th>Fees</th>");
			out.println("<th>Action</th>");
			out.println("</tr>");
			out.println("</thead>");
	
			out.println("<tbody>");
			// ====Index====
			int i = 1;
			for (DoctorModel d : list) {
	
				out.println("<tr>");
				out.println("<td>" + i++ + "</td>");
				out.println("<td>" + d.getName() + "</td>");
				out.println("<td>" + d.getSpecialization() + "</td>");
				out.println("<td>" + d.getMobile() + "</td>");
				out.println("<td>" + d.getEmail() + "</td>");
				out.println("<td>" + d.getFees() + "</td>");
				out.println("<td>");
	
				out.println("<a href='updateDoctor?id=" + d.getId() + "' class='btn btn-warning btn-sm me-2'>Update</a>");
				out.println("<a href='deleteDoctor?id=" + d.getId() + "' class='btn btn-danger btn-sm'>Delete</a>");
				/*
				 * out.println("<button onclick='deleteDoctor?(" + d.getId() +
				 * ")' class='btn btn-danger btn-sm'>Delete</button>");
				 */
	
				
	
				out.println("</td>");
	
				out.println("</tr>");
			}
	
			out.println("</table>");
		}
	
		protected void doPost(HttpServletRequest request, HttpServletResponse response)
				throws ServletException, IOException {
	
			doGet(request, response);
		}
	
	}
