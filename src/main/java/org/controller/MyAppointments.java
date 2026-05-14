package org.controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.List;

import org.DBConfig.dbconnection;
import org.model.AppointmentModel;
import org.service.*;
@WebServlet("/MyAppointments")
public class MyAppointments extends HttpServlet {

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws IOException {

    	 response.setContentType("text/html");

         PrintWriter out = response.getWriter();

         HttpSession session = request.getSession(false);

         if (session == null || session.getAttribute("pid") == null) {

             response.sendRedirect("login.html");
             return;
         }

         int pid = (int) session.getAttribute("pid");

         try {

             Connection conn = dbconnection.getConnection();

             String sql = "SELECT * FROM appointments WHERE pid=?";

             PreparedStatement ps = conn.prepareStatement(sql);

             ps.setInt(1, pid);

             ResultSet rs = ps.executeQuery();

             out.println("<html><head>");

             out.println("<title>My Appointments</title>");

             out.println("<link href='https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css' rel='stylesheet'>");

             out.println("<style>");

             out.println("body{");
             out.println("background:#f4f7fc;");
             out.println("font-family:Arial;");
             out.println("}");

             out.println(".main-box{");
             out.println("margin-top:40px;");
             out.println("}");

             out.println(".card-box{");
             out.println("background:white;");
             out.println("padding:25px;");
             out.println("border-radius:15px;");
             out.println("box-shadow:0 0 10px rgba(0,0,0,0.1);");
             out.println("}");

             out.println("</style>");

             out.println("</head>");

             out.println("<body>");

             out.println("<div class='container main-box'>");

             out.println("<div class='card-box'>");

             out.println("<h2 class='text-primary mb-4'>My Appointments</h2>");

             boolean found = false;

             out.println("<table class='table table-bordered table-hover text-center'>");

             out.println("<tr class='table-dark'>");
             out.println("<th>Appointment ID</th>");
             out.println("<th>Date</th>");
             out.println("<th>Slot Time</th>");
             out.println("<th>Symptoms</th>");
             out.println("<th>Status</th>");
             out.println("</tr>");

             while (rs.next()) {

                 found = true;

                 String status = rs.getString("status");

                 out.println("<tr>");

                 out.println("<td>" + rs.getInt("aid") + "</td>");

                 out.println("<td>" + rs.getDate("adate") + "</td>");

                 out.println("<td>" + rs.getString("slot_time") + "</td>");

                 out.println("<td>" + rs.getString("symptoms") + "</td>");

                 // STATUS COLORS

                 if (status.equalsIgnoreCase("PENDING")) {

                     out.println("<td><span class='badge bg-warning text-dark'>PENDING</span></td>");
                 }

                 else if (status.equalsIgnoreCase("APPROVED")) {

                     out.println("<td><span class='badge bg-success'>APPROVED</span></td>");
                 }

                 else {

                     out.println("<td><span class='badge bg-danger'>REJECTED</span></td>");
                 }

                 out.println("</tr>");
             }

             out.println("</table>");

             if (!found) {

                 out.println("<h4 class='text-danger'>No Appointments Found</h4>");
             }

             out.println("<a href='patientDashboard' class='btn btn-primary'>Back</a>");

             out.println("</div>");

             out.println("</div>");

             out.println("</body></html>");

         }

         catch (Exception e) {

             e.printStackTrace();

             response.getWriter().println(e.getMessage());
         }
     }

     protected void doPost(HttpServletRequest request,
             HttpServletResponse response)
             throws ServletException, IOException {

         doGet(request, response);
     }
 }

