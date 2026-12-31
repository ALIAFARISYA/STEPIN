
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">

    <title>My Portfolio | STEPIN</title>

    <link rel="stylesheet"
          href="${pageContext.request.contextPath}/assets/css/style.css">
</head>

<body>

<div class="app-shell">

    <!-- SIDEBAR -->
    <aside class="sidebar">

        <div class="brand">
            STEPIN<span>.</span>
        </div>

        <div class="side-label">STUDENT MENU</div>

        <a class="nav-link active"
           href="${pageContext.request.contextPath}/portfolio">
            My Portfolio
        </a>

        <a class="nav-link"
           href="${pageContext.request.contextPath}/student/dashboard.jsp">
            Dashboard
        </a>

        <div class="side-note">
            Prototype module<br>
            Manage Portfolio
        </div>

        <div class="sidebar-bottom">
            UMT · Software Engineering
        </div>

    </aside>


    <!-- MAIN CONTENT -->
    <main class="main-content">

        <!-- TOP BAR -->
        <header class="topbar">

            <div>
                <div class="eyebrow">STUDENT WORKSPACE</div>
                <h1>My Portfolio</h1>
                <p>Manage your academic profile, skills and projects.</p>
            </div>

            <div class="user-chip">
                <span class="avatar">ST</span>
                <span>
                    <c:out value="${profile.fullName}"/>
                </span>
            </div>

        </header>


        <!-- ALERT MESSAGES -->
        <c:if test="${param.success == 'profile'}">
            <div class="alert success">
                Portfolio information updated successfully.
            </div>
        </c:if>

        <c:if test="${param.success == 'skill'}">
            <div class="alert success">
                Skill saved successfully.
            </div>
        </c:if>

        <c:if test="${param.success == 'project'}">
            <div class="alert success">
                Project saved successfully.
            </div>
        </c:if>

        <c:if test="${not empty param.error}">
            <div class="alert error">
                Unable to save the information.
                Please check the form and try again.
            </div>
        </c:if>


        <!-- PROFILE SECTION -->
        <section class="profile-card">

            <div class="profile-heading">

                <div class="large-avatar">
                    ST
                </div>

                <div class="profile-title">

                    <div class="eyebrow">
                        STUDENT PROFILE
                    </div>

                    <h2>
                        <c:out value="${profile.fullName}"/>
                    </h2>

                    <p>
                        <c:out value="${profile.programme}"/>
                    </p>

                </div>

            </div>


            <!-- STUDENT INFORMATION -->
            <div class="profile-meta">

                <div>
                    <span>Matric Number</span>
                    <strong>
                        <c:out value="${profile.matricNo}"/>
                    </strong>
                </div>

                <div>
                    <span>University</span>
                    <strong>
                        <c:out value="${profile.universityName}"/>
                    </strong>
                </div>

                <div>
                    <span>Email</span>
                    <strong>
                        <c:out value="${profile.email}"/>
                    </strong>
                </div>

            </div>


            <!-- UPDATE SUMMARY -->
            <form action="${pageContext.request.contextPath}/portfolio"
                  method="post"
                  class="summary-form">

                <input type="hidden"
                       name="action"
                       value="updateSummary">

                <label for="summary">
                    About Me / Portfolio Summary
                </label>

                <textarea id="summary"
                          name="summary"
                          rows="4"
                          maxlength="1500"
                          placeholder="Introduce yourself, your academic interests and career goals..."><c:out value="${profile.summary}"/></textarea>

                <div class="form-footer">

                    <small>
                        Describe your academic interests,
                        experience and career goals.
                    </small>

                    <button type="submit" class="btn btn-dark">
                        Save Profile
                    </button>

                </div>

            </form>

        </section>


        <!-- SKILLS SECTION -->
        <section class="section-block">

            <div class="section-heading">

                <div>
                    <div class="eyebrow">YOUR CAPABILITIES</div>
                    <h2>Skills</h2>
                    <p>
                        Add your skills and indicate your proficiency level.
                    </p>
                </div>

                <span class="count-pill">
                    <c:out value="${skills.size()}"/> skills
                </span>

            </div>


            <div class="content-grid">

                <!-- EXISTING SKILLS -->
                <div class="list-panel">

                    <c:choose>

                        <c:when test="${empty skills}">

                            <div class="empty-state">
                                <h3>No skills added yet</h3>
                                <p>
                                    Use the form to add your first skill.
                                </p>
                            </div>

                        </c:when>


                        <c:otherwise>

                            <c:forEach var="skill" items="${skills}">

                                <div class="item-row">

                                    <div class="item-main">

                                        <strong>
                                            <c:out value="${skill.skillName}"/>
                                        </strong>

                                        <span class="level">
                                            <c:out value="${skill.proficiencyLevel}"/>
                                        </span>

                                    </div>


                                    <!-- EDIT SKILL -->
                                    <form action="${pageContext.request.contextPath}/skills"
                                          method="post"
                                          class="inline-edit">

                                        <input type="hidden"
                                               name="action"
                                               value="update">

                                        <input type="hidden"
                                               name="skillId"
                                               value="${skill.skillId}">

                                        <input type="text"
                                               name="skillName"
                                               value="<c:out value='${skill.skillName}'/>"
                                               maxlength="100"
                                               required
                                               aria-label="Skill name">

                                        <select name="proficiencyLevel"
                                                aria-label="Proficiency level">

                                            <option value="Beginner"
                                                ${skill.proficiencyLevel == 'Beginner' ? 'selected' : ''}>
                                                Beginner
                                            </option>

                                            <option value="Intermediate"
                                                ${skill.proficiencyLevel == 'Intermediate' ? 'selected' : ''}>
                                                Intermediate
                                            </option>

                                            <option value="Advanced"
                                                ${skill.proficiencyLevel == 'Advanced' ? 'selected' : ''}>
                                                Advanced
                                            </option>

                                            <option value="Expert"
                                                ${skill.proficiencyLevel == 'Expert' ? 'selected' : ''}>
                                                Expert
                                            </option>

                                        </select>

                                        <button class="btn btn-small btn-outline"
                                                type="submit">
                                            Update
                                        </button>

                                    </form>

                                </div>

                            </c:forEach>

                        </c:otherwise>

                    </c:choose>

                </div>


                <!-- ADD SKILL FORM -->
                <div class="form-panel">

                    <h3>Add a Skill</h3>

                    <p class="muted">
                        Add a technical or professional skill to your portfolio.
                    </p>

                    <form action="${pageContext.request.contextPath}/skills"
                          method="post"
                          class="stack-form">

                        <input type="hidden"
                               name="action"
                               value="add">

                        <label for="skillName">
                            Skill Name
                        </label>

                        <input type="text"
                               id="skillName"
                               name="skillName"
                               placeholder="e.g. Java Programming"
                               maxlength="100"
                               required>


                        <label for="proficiencyLevel">
                            Proficiency Level
                        </label>

                        <select id="proficiencyLevel"
                                name="proficiencyLevel"
                                required>

                            <option value="Beginner">
                                Beginner
                            </option>

                            <option value="Intermediate" selected>
                                Intermediate
                            </option>

                            <option value="Advanced">
                                Advanced
                            </option>

                            <option value="Expert">
                                Expert
                            </option>

                        </select>


                        <button class="btn btn-primary" type="submit">
                            + Add Skill
                        </button>

                    </form>

                </div>

            </div>

        </section>


        <!-- PROJECTS SECTION -->
        <section class="section-block">

            <div class="section-heading">

                <div>
                    <div class="eyebrow">SHOWCASE YOUR WORK</div>
                    <h2>Projects</h2>
                    <p>
                        Present your academic projects and the technologies used.
                    </p>
                </div>

                <span class="count-pill">
                    <c:out value="${projects.size()}"/> projects
                </span>

            </div>


            <div class="project-layout">

                <!-- PROJECT LIST -->
                <div class="project-list">

                    <c:choose>

                        <c:when test="${empty projects}">

                            <div class="empty-state">
                                <h3>No projects added yet</h3>
                                <p>
                                    Add an academic project to showcase your work.
                                </p>
                            </div>

                        </c:when>


                        <c:otherwise>

                            <c:forEach var="project" items="${projects}">

                                <article class="project-card">

                                    <div class="project-top">

                                        <span class="project-icon">
                                            P
                                        </span>

                                        <span class="project-id">
                                            PROJECT #
                                            <c:out value="${project.projectId}"/>
                                        </span>

                                    </div>


                                    <h3>
                                        <c:out value="${project.projectTitle}"/>
                                    </h3>


                                    <p>
                                        <c:out value="${project.description}"/>
                                    </p>


                                    <div class="tech-line">

                                        <strong>Technologies:</strong>

                                        <c:out value="${project.technologies}"/>

                                    </div>


                                    <c:if test="${not empty project.projectURL}">

                                        <a class="project-url"
                                           href="<c:out value='${project.projectURL}'/>"
                                           target="_blank"
                                           rel="noopener noreferrer">

                                            View Project Link ↗

                                        </a>

                                    </c:if>


                                    <!-- EDIT PROJECT -->
                                    <details class="edit-details">

                                        <summary>
                                            Edit Project
                                        </summary>

                                        <form action="${pageContext.request.contextPath}/projects"
                                              method="post"
                                              class="stack-form edit-project-form">

                                            <input type="hidden"
                                                   name="action"
                                                   value="update">

                                            <input type="hidden"
                                                   name="projectId"
                                                   value="${project.projectId}">


                                            <label>
                                                Project Title
                                            </label>

                                            <input type="text"
                                                   name="projectTitle"
                                                   value="<c:out value='${project.projectTitle}'/>"
                                                   maxlength="180"
                                                   required>


                                            <label>
                                                Description
                                            </label>

                                            <textarea name="description"
                                                      rows="3"
                                                      required><c:out value="${project.description}"/></textarea>


                                            <label>
                                                Technologies
                                            </label>

                                            <input type="text"
                                                   name="technologies"
                                                   value="<c:out value='${project.technologies}'/>">


                                            <label>
                                                Project URL (Optional)
                                            </label>

                                            <input type="url"
                                                   name="projectURL"
                                                   value="<c:out value='${project.projectURL}'/>"
                                                   placeholder="https://github.com/...">


                                            <button class="btn btn-outline"
                                                    type="submit">
                                                Save Changes
                                            </button>

                                        </form>

                                    </details>

                                </article>

                            </c:forEach>

                        </c:otherwise>

                    </c:choose>

                </div>


                <!-- ADD PROJECT FORM -->
                <div class="form-panel add-project-panel">

                    <h3>Add a Project</h3>

                    <p class="muted">
                        Include a project you completed during your studies.
                    </p>


                    <form action="${pageContext.request.contextPath}/projects"
                          method="post"
                          class="stack-form">

                        <input type="hidden"
                               name="action"
                               value="add">


                        <label for="projectTitle">
                            Project Title
                        </label>

                        <input type="text"
                               id="projectTitle"
                               name="projectTitle"
                               maxlength="180"
                               placeholder="e.g. Library Management System"
                               required>


                        <label for="description">
                            Description
                        </label>

                        <textarea id="description"
                                  name="description"
                                  rows="4"
                                  placeholder="Briefly explain your project..."
                                  required></textarea>


                        <label for="technologies">
                            Technologies Used
                        </label>

                        <input type="text"
                               id="technologies"
                               name="technologies"
                               placeholder="e.g. Java, MySQL, HTML, CSS">


                        <label for="projectURL">
                            Project URL (Optional)
                        </label>

                        <input type="url"
                               id="projectURL"
                               name="projectURL"
                               placeholder="https://github.com/...">


                        <button class="btn btn-primary" type="submit">
                            + Add Project
                        </button>

                    </form>

                </div>

            </div>

        </section>


        <!-- FOOTER -->
        <footer>
            STEPIN · Manage Portfolio Prototype · PITA 1
        </footer>

    </main>

</div>

</body>
</html>
