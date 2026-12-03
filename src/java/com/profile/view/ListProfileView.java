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
import java.util.List;
import java.util.ArrayList;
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
public class ListProfileView extends HttpServlet {

    /**
     * Processes requests for both HTTP <code>GET</code> and <code>POST</code>
     * methods.
     *
     * @param request servlet request
     * @param response servlet response
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException if an I/O error occurs
     */
    protected void processRequest(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html;charset=UTF-8");

        List profiles = new ArrayList();
        String search = request.getParameter("search");

        // Database connection
        String url = "jdbc:derby://localhost:1527/StudentProfilesDB";
        String username = "Profiles";
        String password = "yourDatabasePassword";

        String sql = "SELECT * FROM PROFILES.PROFILE";
        if(search != null && !search.trim().isEmpty()){
            sql = "SELECT * FROM PROFILES.PROFILE " 
                + "WHERE STUDENTID LIKE ? OR UPPER(NAME) LIKE ?";
        }

        try {
            Class.forName("org.apache.derby.jdbc.ClientDriver");

            try (Connection conn = DriverManager.getConnection(url, username, password);
                PreparedStatement ps = conn.prepareStatement(sql)) {

                if (search != null && !search.trim().isEmpty()) {
                    ps.setString(1, "%" + search.trim() + "%");
                    ps.setString(2, "%" + search.trim().toUpperCase() + "%");
                }

                ResultSet rs = ps.executeQuery();

                while (rs.next()) {

                    ProfileBean profile = new ProfileBean();

                    profile.setStudentID(rs.getString("STUDENTID"));
                    profile.setName(rs.getString("NAME"));
                    profile.setProgramme(rs.getString("PROGRAMME"));
                    profile.setEmail(rs.getString("EMAIL"));
                    profile.setHobbies(rs.getString("HOBBIES"));
                    profile.setIntroduction(rs.getString("INTRODUCTION"));

                    profiles.add(profile);
                }
            }

        } catch (ClassNotFoundException | SQLException ex) {
            throw new ServletException(
                    "Error retrieving profiles from database", ex);
        }

        // Send data to JSP
        request.setAttribute("profiles", profiles);

        request.getRequestDispatcher("/viewProfiles.jsp")
                .forward(request, response);
    }

    @Override
    protected void doGet(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {
        processRequest(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {
        processRequest(request, response);
    }
}
