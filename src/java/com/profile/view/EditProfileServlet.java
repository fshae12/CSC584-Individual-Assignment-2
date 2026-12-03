/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.profile.view;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import com.profile.model.ProfileBean;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

/**
 *
 * @author PC
 */
public class EditProfileServlet extends HttpServlet {

    String url = "jdbc:derby://localhost:1527/StudentProfilesDB";
    String username = "Profiles";
    String password = "yourDatabasePassword";
    
    protected void doGet(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        String studentID = request.getParameter("studentID");

        String sql = "SELECT * FROM PROFILES.PROFILE WHERE STUDENTID = ?";

        try {
            Class.forName("org.apache.derby.jdbc.ClientDriver");

            try (Connection conn = DriverManager.getConnection(url, username, password);
                 PreparedStatement ps = conn.prepareStatement(sql)) {

                ps.setString(1, studentID);

                ResultSet rs = ps.executeQuery();

                if (rs.next()) {

                    ProfileBean profile = new ProfileBean();

                    profile.setStudentID(rs.getString("STUDENTID"));
                    profile.setName(rs.getString("NAME"));
                    profile.setProgramme(rs.getString("PROGRAMME"));
                    profile.setEmail(rs.getString("EMAIL"));
                    profile.setHobbies(rs.getString("HOBBIES"));
                    profile.setIntroduction(rs.getString("INTRODUCTION"));

                    request.setAttribute("profile", profile);

                    request.getRequestDispatcher("/editProfile.jsp")
                            .forward(request, response);

                } else {
                    response.sendRedirect("ListProfileView");
                }
            }

        } catch (ClassNotFoundException | SQLException ex) {
            throw new ServletException(
                    "Error retrieving profile", ex);
        }
    }
    
    protected void doPost(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");

        String studentID = request.getParameter("studentID");
        String name = request.getParameter("name");
        String programme = request.getParameter("programme");
        String email = request.getParameter("email");
        String hobbies = request.getParameter("hobbies");
        String introduction = request.getParameter("introduction");

        String sql = "UPDATE PROFILES.PROFILE "
                + "SET NAME = ?, PROGRAMME = ?, EMAIL = ?, "
                + "HOBBIES = ?, INTRODUCTION = ? "
                + "WHERE STUDENTID = ?";

        try {
            Class.forName("org.apache.derby.jdbc.ClientDriver");

            try (Connection conn = DriverManager.getConnection(url, username, password);
                 PreparedStatement ps = conn.prepareStatement(sql)) {

                ps.setString(1, name);
                ps.setString(2, programme);
                ps.setString(3, email);
                ps.setString(4, hobbies);
                ps.setString(5, introduction);
                ps.setString(6, studentID);

                ps.executeUpdate();
            }

        } catch (ClassNotFoundException | SQLException ex) {
            throw new ServletException(
                    "Error updating profile", ex);
        }

        response.sendRedirect("ListProfileView");
    }

}
