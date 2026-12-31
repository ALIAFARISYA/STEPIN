
<%@page contentType="text/html" pageEncoding="UTF-8"%>

<%
    String contextPath = request.getContextPath();
    String error = (String) request.getAttribute("error");
%>

<!DOCTYPE html>
<html lang="en">

<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">

    <title>Create Account | STEPIN</title>

    <link rel="stylesheet"
          href="<%= contextPath %>/assets/css/style.css">
</head>

<body class="auth-page">

<div class="auth-container">

    <div class="auth-header">

        <div class="auth-logo">STEPIN</div>

        <h1>Create Account</h1>

        <p>Join the STEPIN internship platform.</p>

    </div>


    <% if (error != null) { %>

        <div class="alert error">
            <%= error %>
        </div>

    <% } %>


    <form action="<%= contextPath %>/register" method="post">

        <!-- FULL NAME -->
        <div class="form-group">

            <label>Full Name</label>

            <input type="text"
                   name="name"
                   placeholder="Enter your full name"
                   required>

        </div>


        <!-- EMAIL -->
        <div class="form-group">

            <label>Email Address</label>

            <input type="email"
                   name="email"
                   placeholder="Enter your email address"
                   required>

        </div>


        <!-- PASSWORD -->
        <div class="form-group">

            <label>Password</label>

            <input type="password"
                   name="password"
                   placeholder="Create a password"
                   minlength="8"
                   required>

            <small>
                Password must contain at least 8 characters.
            </small>

        </div>


        <!-- ROLE -->
        <div class="form-group">

            <label>Register As</label>

            <select name="role" id="role" required>

                <option value="">Select Role</option>

                <option value="Student">Student</option>

                <option value="Employer">Employer</option>

            </select>

        </div>


        <!-- STUDENT INFORMATION -->
        <div id="studentFields"
             class="role-fields"
             style="display:none;">

            <h3>Student Information</h3>

            <div class="form-group">

                <label>Matric Number</label>

                <input type="text"
                       name="matricNo"
                       placeholder="Enter matric number">

            </div>


            <div class="form-group">

                <label>Programme</label>

                <input type="text"
                       name="programme"
                       placeholder="e.g. Software Engineering">

            </div>


            <div class="form-group">

                <label>University</label>

                <input type="text"
                       name="university"
                       placeholder="Enter university name">

            </div>

        </div>


        <!-- EMPLOYER INFORMATION -->
        <div id="employerFields"
             class="role-fields"
             style="display:none;">

            <h3>Company Information</h3>

            <div class="form-group">

                <label>Company Name</label>

                <input type="text"
                       name="companyName"
                       placeholder="Enter company name">

            </div>


            <div class="form-group">

                <label>Company Website</label>

                <input type="url"
                       name="website"
                       placeholder="https://example.com">

            </div>


            <div class="form-group">

                <label>Company Address</label>

                <textarea name="address"
                          placeholder="Enter company address"
                          rows="3"></textarea>

            </div>

        </div>


        <!-- SUBMIT -->
        <button type="submit" class="auth-button">
            Create Account
        </button>

    </form>


    <div class="auth-footer">

        Already have an account?

        <a href="<%= contextPath %>/login.jsp">
            Login
        </a>

    </div>

</div>


<script>

    const roleSelect = document.getElementById("role");

    const studentFields =
        document.getElementById("studentFields");

    const employerFields =
        document.getElementById("employerFields");


    function updateRoleFields() {

        const role = roleSelect.value;

        const isStudent = role === "Student";

        const isEmployer = role === "Employer";


        studentFields.style.display =
            isStudent ? "block" : "none";

        employerFields.style.display =
            isEmployer ? "block" : "none";


        studentFields.querySelectorAll("input").forEach(input => {

            input.required = isStudent;

            input.disabled = !isStudent;

        });


        employerFields.querySelectorAll("input, textarea").forEach(input => {

            input.required =
                isEmployer && input.name === "companyName";

            input.disabled = !isEmployer;

        });

    }


    roleSelect.addEventListener("change", updateRoleFields);

    updateRoleFields();

</script>

</body>
</html>
