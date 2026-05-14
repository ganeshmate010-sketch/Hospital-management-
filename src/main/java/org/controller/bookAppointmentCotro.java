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

import org.DBConfig.dbconnection;
import org.model.AppointmentModel;
import org.service.*;


@WebServlet("/bookAppointmentCotro")
public class bookAppointmentCotro extends HttpServlet {
	  AppointmentService service = new AppointmentServiceImpl();
	@Override
	protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws IOException {
System.out.println("Post Hit");
        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        HttpSession session = request.getSession(false);
        if (session == null || session.getAttribute("pid") == null) {
            response.sendRedirect("login.html");
            return;
        }

        String dids = request.getParameter("did");

        if (dids == null) {
            out.println("Doctor not selected");
            return;
        }

        int did = Integer.parseInt(dids);

        out.println("<html><head>");
        out.println("<link href='https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css' rel='stylesheet'>");
        out.println("</head><body class='bg-light'>");

        out.println("<div class='container mt-5'>");
        out.println("<div class='card p-4 shadow'>");

        out.println("<h3>Book Appointment</h3>");

        out.println("<form method='post' action='bookAppointmentCotro'>");

        // hidden doctor id
        out.println("<input type='hidden' name='did' value='" + did + "'/>");

        // DATE
        out.println("<label>Date</label>");
        out.println("<input type='date' name='adate' class='form-control' min='" 
                + java.time.LocalDate.now() + "'><br>");

        // SLOT
        out.println("<label>Time Slot</label>");
        out.println("<select name='slot_time' class='form-control' required>");
        out.println("<option>10:00 AM</option>");
        out.println("<option>12:00 PM</option>");
        out.println("<option>02:00 PM</option>");
        out.println("<option>04:00 PM</option>");
        out.println("</select><br>");

        // SYMPTOMS
        out.println("<label>Symptoms</label>");
        out.println("<textarea name='symptoms' class='form-control' required></textarea><br>");

        out.println("<button class='btn btn-success'>Confirm Book</button>");
        out.println("<a href='patientDashboard' class='btn btn-primary edit-btn'>Back</a>");

        out.println("</form>");

        out.println("</div></div>");
        out.println("</body></html>");
    }


@Override
protected void doPost(HttpServletRequest request, HttpServletResponse response)
        throws ServletException, IOException {

    HttpSession session = request.getSession(false);

    int pid = (int) session.getAttribute("pid");

	int did = Integer.parseInt(request.getParameter("did")); 
    String adate = request.getParameter("adate");
    String slot = request.getParameter("slot_time");
    String symptoms = request.getParameter("symptoms");

    try {
        Connection conn = dbconnection.getConnection();

        String sql = "INSERT INTO appointments(pid,did,adate,slot_time,symptoms,status) VALUES(?,?,?,?,?)";

        PreparedStatement ps = conn.prepareStatement(sql);

        ps.setInt(1, pid);
		 ps.setInt(2, did); 
        ps.setDate(2, java.sql.Date.valueOf(adate));
        ps.setString(3, slot);
        ps.setString(4, symptoms);
        ps.setString(5, "PENDING");

        ps.executeUpdate();

        // AFTER SAVE → redirect
        response.sendRedirect("patientDashboard");

    } catch (Exception e) {
        e.printStackTrace();
        response.getWriter().println("Booking Failed");
    }
}
}
