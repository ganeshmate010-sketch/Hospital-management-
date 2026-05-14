package org.controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.*;
import java.io.PrintWriter;

import org.model.PatientModel;
import org.service.patientService;
import org.service.patientServiceImpl;

@WebServlet("/patientDashboard")
public class patientDashboard extends HttpServlet {

	@Override
	protected void doGet(HttpServletRequest request,

			HttpServletResponse response)

			throws ServletException, IOException {


        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        HttpSession session = request.getSession(false);

        if (session == null || session.getAttribute("pid") == null) {
            response.sendRedirect("login.html");
            return;
        }

        Integer pid = (Integer) session.getAttribute("pid");

        patientService ps = new patientServiceImpl();
        PatientModel p = ps.getPatientById(pid);

        if (p == null) {
            response.sendRedirect("login.html");
            return;
        }

        out.println("<!DOCTYPE html>");
        out.println("<html>");
        out.println("<head>");
        out.println("<meta charset='UTF-8'>");
        out.println("<title>Patient Dashboard</title>");

        out.println("<link href='https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css' rel='stylesheet'>");

        // ================= CSS =================
        out.println("<style>");
        out.println("body{");
        out.println("margin:0;");
        out.println("font-family:Arial;");
        out.println("background:url('https://images.unsplash.com/photo-1551190822-a9333d879b1f') no-repeat center center fixed;");
        out.println("background-size:cover;");
        out.println("}");

        // SIDEBAR FIXED
        out.println(".sidebar{");
        out.println("width:250px;");
        out.println("height:100vh;");
        out.println("background:#198754;");
        out.println("position:fixed;");
        out.println("top:0;");
        out.println("left:0;");
        out.println("padding-top:20px;");
        out.println("}");

        out.println(".sidebar a{");
        out.println("display:block;");
        out.println("color:white;");
        out.println("padding:15px;");
        out.println("text-decoration:none;");
        out.println("font-size:18px;");
        out.println("}");

        out.println(".sidebar a:hover{");
        out.println("background:white;");
        out.println("color:#198754;");
        out.println("border-radius:5px;");
        out.println("}");

        // MAIN CONTENT
        out.println(".main{");
        out.println("margin-left:260px;");
        out.println("padding:20px;");
        out.println("}");

        out.println(".card-box{");
        out.println("background:white;");
        out.println("padding:20px;");
        out.println("border-radius:15px;");
        out.println("box-shadow:0 0 10px rgba(0,0,0,0.1);");
        out.println("}");

        out.println("</style>");

        out.println("</head>");
        out.println("<body>");

        // ================= SIDEBAR =================
        out.println("<div class='sidebar'>");

        out.println("<h3 class='text-white text-center'>PATIENT</h3>");
        out.println("<hr class='text-white'>");

        out.println("<a href='patientDashboard'>Dashboard</a>");
        out.println("<a href='PviewDoctor'>View Doctors</a>");
        out.println("<a href='MyAppointments'>MyAppointments</a>");
        out.println("<a href='ProfileContr'>Profile</a>");
        out.println("<a href='logout'>Logout</a>");

        out.println("</div>");

        // ================= MAIN CONTENT =================
      

        

        out.println("</div>");

        out.println("</div>");

        out.println("</body>");
        out.println("</html>");
    }
}