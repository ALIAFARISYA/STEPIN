<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>

<%
    String ctx = request.getContextPath();
%>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Admin Dashboard | STEPIN</title>
    <link rel="stylesheet" href="<%=ctx%>/assets/css/style.css">

    <style>
        body { margin:0; font-family:Arial,sans-serif; background:#f4f5f8; color:#20242b; }
        .layout { display:flex; min-height:100vh; }
        .sidebar { width:230px; background:#171b24; color:white; padding:28px 20px; box-sizing:border-box; }
        .brand { font-size:25px; font-weight:bold; margin-bottom:35px; }
        .menu a { display:block; color:#d8dce5; text-decoration:none; padding:13px 15px; margin:7px 0; border-radius:8px; }
        .menu a:hover, .menu a.active { background:#343b4b; color:white; }
        .main { flex:1; padding:35px; }
        .top { display:flex; justify-content:space-between; align-items:center; margin-bottom:30px; }
        .top h1 { margin:0; font-size:27px; }
        .logout { background:#e9edf5; padding:10px 16px; border-radius:7px; color:#222; text-decoration:none; }
        .cards { display:grid; grid-template-columns:repeat(4,1fr); gap:18px; }
        .stat { background:white; padding:24px; border-radius:12px; box-shadow:0 2px 10px #0000000b; }
        .stat p { color:#777; margin:0 0 14px; }
        .stat h2 { font-size:30px; margin:0; }
        .welcome { background:white; margin-top:25px; padding:25px; border-radius:12px; }
        .welcome h2 { margin-top:0; }
        @media(max-width:850px) { .cards {grid-template-columns:repeat(2,1fr);} }
        @media(max-width:600px) { .layout {display:block;} .sidebar {width:100%;} .cards {grid-template-columns:1fr;} .main {padding:20px;} }
    </style>
</head>

<body>
<div class="layout">

    <aside class="sidebar">
        <div class="brand">STEPIN</div>

        <nav class="menu">
            <a class="active" href="<%=ctx%>/admin/dashboard">Dashboard</a>
            <a href="<%=ctx%>/admin/accounts">Manage Accounts</a>
            <a href="<%=ctx%>/admin/listings">Manage Listings</a>
            <a href="<%=ctx%>/admin/reviews">Manage Reviews</a>
            <a href="<%=ctx%>/logout">Logout</a>
        </nav>
    </aside>

    <main class="main">
        <div class="top">
            <div>
                <h1>Administrator Dashboard</h1>
                <p>Manage and monitor the STEPIN platform.</p>
            </div>
            <a class="logout" href="<%=ctx%>/logout">Logout</a>
        </div>

        <div class="cards">
            <div class="stat">
                <p>Total Students</p>
                <h2><c:out value="${stats.students}"/></h2>
            </div>

            <div class="stat">
                <p>Total Employers</p>
                <h2><c:out value="${stats.employers}"/></h2>
            </div>

            <div class="stat">
                <p>Internship Listings</p>
                <h2><c:out value="${stats.listings}"/></h2>
            </div>
        </div>
    </main>

</div>
</body>
</html>