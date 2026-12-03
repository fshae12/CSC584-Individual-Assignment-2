
package com.profile.view;

import com.profile.model.ProfileBean;
import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/PersonalProfileServlet")
public class PersonalProfileServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");

        //data from HTML
        String studentID = request.getParameter("studentID");
        String name = request.getParameter("name");
        String programme = request.getParameter("programme");
        String email = request.getParameter("email");
        String hobbies = request.getParameter("hobbies");
        String introduction = request.getParameter("introduction");

        //JavaBean
        ProfileBean profile = new ProfileBean();

        profile.setStudentID(studentID);
        profile.setName(name);
        profile.setProgramme(programme);
        profile.setEmail(email);
        profile.setHobbies(hobbies);
        profile.setIntroduction(introduction);

        //database
        String url = "jdbc:derby://localhost:1527/StudentProfilesDB";
        String username = "Profiles";
        String password = "yourDatabasePassword";

        String sql = "INSERT INTO PROFILES.PROFILE "
                + "(STUDENTID, NAME, PROGRAMME, "
                + "EMAIL, HOBBIES, INTRODUCTION) "
                + "VALUES (?, ?, ?, ?, ?, ?)";

        try {
            Class.forName("org.apache.derby.jdbc.ClientDriver");

            try (Connection conn = DriverManager.getConnection(url, username, password);
                 PreparedStatement ps = conn.prepareStatement(sql)) {

                ps.setString(1, profile.getStudentID());
                ps.setString(2, profile.getName());
                ps.setString(3, profile.getProgramme());
                ps.setString(4, profile.getEmail());
                ps.setString(5, profile.getHobbies());
                ps.setString(6, profile.getIntroduction());

                ps.executeUpdate();
            }

        } catch (ClassNotFoundException | SQLException ex) {
            throw new ServletException(
                    "Error saving profile into database", ex);
        }

        //send data to JSP
        request.setAttribute("profile", profile);
        request.setAttribute("studentID", studentID);
        request.setAttribute("name", name);
        request.setAttribute("programme", programme);
        request.setAttribute("email", email);
        request.setAttribute("hobbies", hobbies);
        request.setAttribute("introduction", introduction);

        request.getRequestDispatcher("/personal_profile.jsp")
                .forward(request, response);
    }
}
