package org.controller;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
import java.io.PrintWriter;

import org.model.PatientModel;
import org.service.patientService;
import org.service.patientServiceImpl;


@WebServlet("/ProfileContr")
public class ProfileContr extends HttpServlet {

   
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		  response.setContentType("text/html");
	        PrintWriter out = response.getWriter();

	        HttpSession session = request.getSession(false);

	        if (session == null || session.getAttribute("pid") == null) {
	            response.sendRedirect("Login.html");
	            return;
	        }

	        int pid = (int) session.getAttribute("pid");

	        patientService service = new patientServiceImpl();
	        
	        PatientModel p = service.getPatientById(pid);

	        out.println("<html><head>");

	        out.println("<link href='https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css' rel='stylesheet'>");

	        out.println("<style>");

	        out.println("body{");
	        out.println("margin:0;");
	        out.println("font-family:Arial;");
	        out.println("background:linear-gradient(135deg,#74ebd5,#ACB6E5);");
	        out.println("}");

	        out.println(".card-box{");
	        out.println("background:white;");
	        out.println("max-width:420px;");
	        out.println("margin:80px auto;");
	        out.println("padding:30px;");
	        out.println("border-radius:20px;");
	        out.println("box-shadow:0 10px 25px rgba(0,0,0,0.2);");
	        out.println("text-align:center;");
	        out.println("}");

	        out.println(".profile-img{");
	        out.println("width:110px;");
	        out.println("height:110px;");
	        out.println("border-radius:50%;");
	        out.println("object-fit:cover;");
	        out.println("margin-bottom:15px;");
	        out.println("border:3px solid #198754;");
	        out.println("}");

	        out.println(".info{");
	        out.println("font-size:16px;");
	        out.println("margin:5px 0;");
	        out.println("}");

	        out.println(".edit-btn{");
	        out.println("margin-top:20px;");
	        out.println("width:100%;");
	        out.println("}");

	        out.println("</style>");

	        out.println("</head><body>");

	        out.println("<div class='card-box'>");

	        if (p != null) {

	            out.println("<img class='profile-img' src='https://cdn-icons-png.flaticon.com/512/3135/3135715.png'>");

	            out.println("<h4>" + p.getName() + "</h4>");
	            out.println("<p class='text-muted'>Patient Profile</p>");

	            out.println("<hr>");

	            out.println("<div class='info'><b>ID:</b> " + p.getId() + "</div>");
	            out.println("<div class='info'><b>Age:</b> " + p.getAge() + "</div>");
	            out.println("<div class='info'><b>Gender:</b> " + p.getGender() + "</div>");
	            out.println("<div class='info'><b>Mobile:</b> " + p.getMobile() + "</div>");
	            out.println("<div class='info'><b>Disease:</b> " + p.getDisease() + "</div>");

	            out.println("<a href='EditProfileContr' class='btn btn-primary edit-btn'>✏️ Edit Profile</a>");
	            out.println("<a href='patientDashboard' class='btn btn-primary edit-btn'>Back</a>");
	        } else {
	            out.println("<h5 class='text-danger'>Patient not found</h5>");
	        }

	        out.println("</div>");

	        out.println("</body></html>");
	}
	

	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		doGet(request, response);
	}

}
