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

import org.DBConfig.dbconnection;
import org.service.*;

@WebServlet("/AdminAppointmentController")
public class AdminAppointmentController extends HttpServlet {

    private static final long serialVersionUID = 1L;

    AppointmentService service = new AppointmentServiceImpl();

    protected void doGet(HttpServletRequest request,
            HttpServletResponse response)
            throws IOException {

        response.setContentType("text/html");

        PrintWriter out = response.getWriter();

        HttpSession session = request.getSession(false);

        if(session == null || session.getAttribute("did")==null){

            response.sendRedirect("login.html");
            return;
        }

        try {

            Connection conn = dbconnection.getConnection();

            PreparedStatement ps = conn.prepareStatement(

            "SELECT appointments.*, patients.pname " +

            "FROM appointments " +

            "INNER JOIN patients " +

            "ON appointments.pid = patients.pid"

            );

            ResultSet rs = ps.executeQuery();

            out.println("<html>");

            out.println("<head>");

            out.println("<title>Admin Appointments</title>");

            out.println("<link href='https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css' rel='stylesheet'>");

            out.println("<style>");

            out.println("body{");
            out.println("background:#eef2f7;");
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

            out.println("<h2 class='text-success mb-4'>All Appointments</h2>");

            out.println("<table class='table table-bordered table-hover text-center'>");

            out.println("<tr class='table-dark'>");

            out.println("<th>Appointment ID</th>");
            out.println("<th>Patient ID</th>");
            out.println("<th>Patient Name</th>");
            out.println("<th>Date</th>");
            out.println("<th>Slot</th>");
            out.println("<th>Symptoms</th>");
            out.println("<th>Status</th>");
            out.println("<th>Action</th>");

            out.println("</tr>");

            while(rs.next()){

                int aid = rs.getInt("aid");

                String status = rs.getString("status");

                out.println("<tr>");

                out.println("<td>"+aid+"</td>");

                out.println("<td>"+rs.getInt("pid")+"</td>");

                out.println("<td>"+rs.getString("pname")+"</td>");

                out.println("<td>"+rs.getDate("adate")+"</td>");

                out.println("<td>"+rs.getString("slot_time")+"</td>");

                out.println("<td>"+rs.getString("symptoms")+"</td>");

                // STATUS

                if(status.equalsIgnoreCase("PENDING")){

                    out.println("<td><span class='badge bg-warning text-dark'>PENDING</span></td>");
                }

                else if(status.equalsIgnoreCase("APPROVED")){

                    out.println("<td><span class='badge bg-success'>APPROVED</span></td>");
                }

                else{

                    out.println("<td><span class='badge bg-danger'>REJECTED</span></td>");
                }

                // ACTION BUTTONS

                out.println("<td>");

                out.println("<a href='UpdatesStatusController?aid="
                        + aid
                        + "&status=APPROVED' class='btn btn-success btn-sm'>Approve</a>");

                out.println(" ");

                out.println("<a href='UpdatesStatusController?aid="
                        + aid
                        + "&status=REJECTED' class='btn btn-danger btn-sm'>Reject</a>");

                out.println("</td>");

                out.println("</tr>");
            }

            out.println("</table>");

            out.println("<a href='DoctorDashboard' class='btn btn-primary'>Back</a>");

            out.println("</div>");

            out.println("</div>");

            out.println("</body>");

            out.println("</html>");

        }

        catch(Exception e){

            e.printStackTrace();

            out.println(e.getMessage());
        }
    }

    protected void doPost(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        doGet(request, response);
    }
}