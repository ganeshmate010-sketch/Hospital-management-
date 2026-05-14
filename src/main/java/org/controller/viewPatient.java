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

import org.model.PatientModel;
import org.service.patientService;
import org.service.patientServiceImpl;

@WebServlet("/viewPatient")
public class viewPatient extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
  
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
	    response.setContentType("text/html");
		patientService service=new patientServiceImpl();
	
		List<PatientModel> list=service.getAllpatient();
		
		PrintWriter out=response.getWriter();
		
	    RequestDispatcher rd = request.getRequestDispatcher("AdminDashboard.html");
        rd.include(request, response);
        
        
        out.println("<link href='https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css' rel='stylesheet'>");

        out.println("<div class='container mt-4'>");

        out.println("<h2 class='text-center text-primary mb-4'>Patient List</h2>");

        out.println("<table class='table table-bordered table-striped table-hover text-center'>");

        out.println("<thead class='table-dark'>");
        out.println("<tr>");
        out.println("<th>ID</th>");
        out.println("<th>Name</th>");
        out.println("<th>Age</th>");
        out.println("<th>Gender</th>");
        out.println("<th>Mobile</th>");
        out.println("<th>Disease</th>");
//        out.println("<th>password</th>");
//        out.println("<th>role</th>");
        out.println("</tr>");
        out.println("</thead>");

        out.println("<tbody>");
        //====Index====
      int i=1; 
        for (PatientModel d : list) {

            out.println("<tr>");
            out.println("<td>" + i++ + "</td>");
            out.println("<td>" + d.getName() + "</td>");
            out.println("<td>" + d.getAge() + "</td>");
            out.println("<td>" + d.getGender() + "</td>");
            out.println("<td>" + d.getMobile() + "</td>");
            out.println("<td>" + d.getDisease() + "</td>");
//            out.println("<td>" + d.getPassword() + "</td>");
//            out.println("<td>" + d.getRole() + "</td>");
            
            out.println("</tr>");
        }

        out.println("</table>");
    }
		
	

	
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		doGet(request, response);
	}

}
