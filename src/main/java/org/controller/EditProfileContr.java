package org.controller;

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

/**
 * Servlet implementation class EditProfileContr
 */
@WebServlet("/EditProfileContr")
public class EditProfileContr extends HttpServlet {

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws IOException {

        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        HttpSession session = request.getSession(false);
        int id = (int) session.getAttribute("pid");

        patientService service = new patientServiceImpl();
        PatientModel p = service.getPatientById(id);

        out.println("<html><head>");
        out.println("<link href='https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css' rel='stylesheet'>");
        out.println("</head><body class='bg-light'>");

        out.println("<div class='container mt-4'>");
        out.println("<div class='card p-4 shadow'>");

        out.println("<h3 class='text-primary' href='EditProfileContr'>Edit Profile</h3>");

        out.println("<form method='post' action='UpdateProfile'>");

        out.println("<input type='hidden' name='id' value='" + p.getId() + "'>");

        out.println("Name:<input class='form-control' name='name' value='" + p.getName() + "'><br>");
        out.println("Age:<input class='form-control' name='age' value='" + p.getAge() + "'><br>");
        out.println("Gender:<input class='form-control' name='gender' value='" + p.getGender() + "'><br>");
        out.println("Mobile:<input class='form-control' name='mobile' value='" + p.getMobile() + "'><br>");
        out.println("Disease:<input class='form-control' name='disease' value='" + p.getDisease() + "'><br>");

        out.println("<button class='btn btn-success w-100'>Update Profile</button>");

        out.println("</form>");

        out.println("</div></div>");
        out.println("</body></html>");
    }

	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		doGet(request, response);
	}

}
