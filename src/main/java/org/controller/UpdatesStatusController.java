package org.controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

import org.service.AppointmentService;
import org.service.AppointmentServiceImpl;

/**
 * Servlet implementation class UpdatesStatusController
 */
@WebServlet("/UpdatesStatusController")
public class UpdatesStatusController extends HttpServlet {

    AppointmentService service =
            new AppointmentServiceImpl();

    protected void doGet(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        int aid =
                Integer.parseInt(request.getParameter("aid"));

        String status =
                request.getParameter("status");

        service.updateStatus(aid, status);

        response.sendRedirect("AdminAppointmentController");
    }

    protected void doPost(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        doGet(request, response);
    }
    
}
