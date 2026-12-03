<%-- 
    Document   : editProfile
    Created on : Dec 2, 2026, 1:02:16 AM
    Author     : PC
--%>

<%@page import="com.profile.model.ProfileBean"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Edit Student Page</title>
        <link rel="stylesheet" href="styleProfile.css">
    </head>
    <body>
        <div class="container">
            
            <%
                ProfileBean profile = (ProfileBean) request.getAttribute("profile");

                if (profile == null) {
                    response.sendRedirect("ListProfileView");
                    return;
                }
            %>
            
            <h1>Edit Student Profile(<%= profile.getStudentID() %>)</h1>
            <p class="subtitle">
                Update profile details
            </p>
            
            <form action="EditProfileServlet" method="post">

                <label>Name:</label>
                <input type="text" name="name" value="<%= profile.getName() %>" required
                       oninvalid="this.setCustomValidity('This field is required.')"
                       oninput="this.setCustomValidity('')"><br>
                <label>Student ID:</label>
                <input type="text" name="studentID" value="<%= profile.getStudentID() %>" readonly><br>
                <label>Programme:</label>
                <input type="text" name="programme" value="<%= profile.getProgramme() %>" required
                       oninvalid="this.setCustomValidity('This field is required.')"
                       oninput="this.setCustomValidity('')"><br>
                <label>Email:</label>
                <input type="text" name="email" value="<%= profile.getEmail() %>" required
                       oninvalid="this.setCustomValidity('This field is required.')"
                       oninput="this.setCustomValidity('')"><br>
                <label>Hobbies:</label>
                <input type="text" name="hobbies" value="<%= profile.getHobbies() %>" required
                       oninvalid="this.setCustomValidity('This field is required.')"
                       oninput="this.setCustomValidity('')"><br>
                <label>Short Self-Introduction:</label>
                <textarea name="introduction" required
                       oninvalid="this.setCustomValidity('This field is required.')"
                       oninput="this.setCustomValidity('')"><%= profile.getIntroduction() %>
                </textarea><br>

                <button type="submit">Save</button>
            </form>
            <p class="navigation">
                <a href="ListProfileView">Cancel</a>
            </p>
        </div>
    </body>
</html>
