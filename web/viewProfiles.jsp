<%-- 
    Document   : viewProfiles
    Created on : Nov 29, 2026, 1:51:16 AM
    Author     : PC
--%>

<%@page import="java.util.List"%>
<%@page import="com.profile.model.ProfileBean"%>
<%@page import="java.util.Iterator"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <link rel="stylesheet" href="styleProfile.css">
        <title>List Profiles Student</title>
    </head>
    <body>
        <div class="container list-container">
            <h1>Student Profiles</h1>
            <p class="subtitle">Registered student profiles</p>
            <form action="ListProfileView" method="get" class="search-form">
                <input type="text" name="search" placeholder="Enter Student ID or Name">
                <button type="submit">Search</button>
                <a href="ListProfileView">Clear</a>
            </form>
            <br>

            <%
                List profiles = (List)request.getAttribute("profiles");
            %>

            <p class="total-profiles">Total Profiles: <%= profiles.size() %></p>

            <table>
                <tr>
                    <th>Student ID</th>
                    <th>Name</th>
                    <th>Programme</th>
                    <th>Email</th>
                    <th>Hobbies</th>
                    <th>Introduction</th>
                    <th>Action</th>
                </tr>

                <%
                    Iterator it = profiles.iterator();

                    while(it.hasNext()){
                        ProfileBean profile = (ProfileBean) it.next();
                %>

                <tr>
                    <td><%= profile.getStudentID() %></td>
                    <td><%= profile.getName() %></td>
                    <td><%= profile.getProgramme() %></td>
                    <td><%= profile.getEmail() %></td>
                    <td><%= profile.getHobbies() %></td>
                    <td><%= profile.getIntroduction() %></td>
                    <td>
                        <form action="EditProfileServlet" method="get">
                            <input type="hidden" name="studentID" value="<%= profile.getStudentID() %>">
                            <button type="submit">Edit</button>
                        </form>
                        <form action="DeleteProfileServlet" method="post" onsubmit="return confirm('Are you sure you want to delete this profile?');">
                             <input type="hidden" name="studentID" value="<%= profile.getStudentID() %>">
                            <button type="submit">Delete</button>
                        </form>
                    </td>
                </tr>

                <%
                    }
                %>

            </table>

            <br>
            <p class="navigation"> 
            <a href="personal_profile.html" class="btn-create">
                Create new Student Profile</a>
            </p>
            <p class="navigation">
                <a href="index.html">
                    Back to Home Page
                </a>
            </p>
        </div>
    </body>
</html>
