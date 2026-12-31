
<%@page contentType="text/html" pageEncoding="UTF-8"%>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Login | STEPIN</title>
    <link rel="stylesheet"
          href="${pageContext.request.contextPath}/assets/css/style.css">
</head>

<body class="auth-page">

<div class="auth-container">

    <div class="auth-header">
        <div class="auth-logo">STEPIN<span>.</span></div>
        <h1>Welcome Back</h1>
        <p>Login to access your STEPIN account.</p>
    </div>

    <% if (request.getAttribute("error") != null) { %>
        <div class="alert error">
            <%= request.getAttribute("error") %>
        </div>
    <% } %>

    <% if ("true".equals(request.getParameter("registered"))) { %>
        <div class="alert success">
            Registration successful! Please login.
        </div>
    <% } %>

    <form action="<%= request.getContextPath() %>/login"
          method="POST">

        <label>Email Address</label>
        <input type="email"
               name="email"
               placeholder="Enter your email"
               autocomplete="username"
               required>

        <label>Password</label>
        <input type="password"
               name="password"
               placeholder="Enter your password"
               autocomplete="current-password"
               required>

        <button type="submit" class="auth-button">
            Login
        </button>

    </form>

    <p class="auth-footer">
        Don't have an account?
        <a href="<%= request.getContextPath() %>/register.jsp">
            Create Account
        </a>
    </p>

</div>

</body>
</html>
