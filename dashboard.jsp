
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%
    String contextPath = request.getContextPath();

    if (session.getAttribute("userId") == null ||
        !"Student".equals(session.getAttribute("role"))) {
        response.sendRedirect(contextPath + "/login.jsp");
        return;
    }
%>

<!DOCTYPE html>
<html>
<head>
    <title>Student Dashboard | STEPIN</title>
    <link rel="stylesheet" href="<%= contextPath %>/assets/css/style.css">
</head>
<body>
<div class="app-shell">
    <aside class="sidebar">
        <h2 class="brand">STEPIN</h2>
        <p class="side-label">STUDENT MENU</p>

        <a class="nav-link" href="<%= contextPath %>/student/dashboard.jsp">Dashboard</a>
        <a class="nav-link" href="<%= contextPath %>/portfolio">My Portfolio</a>
        <a class="nav-link" href="<%= contextPath %>/logout">Logout</a>
    </aside>

    <main class="main-content">
        <header class="topbar">
            <h2>Student Dashboard</h2>
            <span class="user-chip">Student</span>
        </header>

        <section class="section-block">
            <h1>Welcome to STEPIN!</h1>
            <p>Discover internship opportunities and showcase your skills.</p>
        </section>

        <div class="content-grid">
            <div class="profile-card">
                <h3>My Portfolio</h3>
                <p>Manage your academic information, skills and projects.</p>
                <a class="btn" href="<%= contextPath %>/portfolio">View Portfolio</a>
            </div>
        </div>
    </main>
</div>
</body>
</html>
